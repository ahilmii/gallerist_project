package org.ahilmi.gallerist.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.ahilmi.gallerist.exception.BaseException;
import org.ahilmi.gallerist.exception.ErrorMessage;
import org.ahilmi.gallerist.exception.MessageType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    /* İşte bu noktada JWTAuthenticationFilter devreye giriyor — session'ın yaptığı işi, her istekte gelen
    JWT token'ı okuyarak siz manuel yapıyorsunuz. */

    @Autowired
    private JWTService jwtService;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        if(header==null) {
            filterChain.doFilter(request, response);
            return;
            /*
            Authorization header'ı, sadece token'ın taşındığı yerin adı. HTTP standardında bu header, tarihsel olarak
            "yetkilendirme bilgisi" taşımak için tanımlanmış, ama pratikte hem authentication hem authorization bilgisini taşıyan
            token'lar (JWT gibi) burada gönderiliyor. Yani header'ın ismi "Authorization" olsa da, içindeki JWT token aslında hem
            "bu kullanıcı kim" (authentication) hem "bu kullanıcının rolleri ne" (authorization) bilgisini taşıyor.

            Eğer header hiç yoksa (kullanıcı token göndermemiş), bu filtrenin yapacağı bir şey yok — isteği zincirdeki bir sonraki
            filtreye (filterChain.doFilter) geçiriyoruz ve return ile metottan çıkıyoruz.

            Bu, örneğin login ya da register gibi authentication gerektirmeyen endpoint'lere erişimi engellemiyor;
            onay/red kararı daha sonra (endpoint'in kendi güvenlik kuralına göre) veriliyor.
            */
        }

        String token;
        String username;

        token = header.substring(7);
        try {
            username = jwtService.getUsernameByToken(token);
            if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                if(userDetails!=null && jwtService.isTokenValid(token)) {
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, null, userDetails.getAuthorities());
                    authenticationToken.setDetails(userDetails);

                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                }
            }
            /*
            SecurityContextHolder, Spring Security'nin o anki isteğe ait güvenlik bilgisini (kim giriş yapmış, hangi yetkilere sahip)
            tuttuğu yer. Eğer zaten authentication set edilmişse (örneğin başka bir filtre yapmışsa), tekrar yapmaya gerek yok
            — gereksiz işlemi önlüyoruz.
            */
        }
        catch(ExpiredJwtException ex) {
            throw new BaseException(new ErrorMessage(MessageType.TOKEN_IS_EXPIRED, ex.getMessage()));
        }
        catch (Exception e) {
            throw new BaseException(new ErrorMessage(MessageType.GENERAL_EXCEPTION, e.getMessage()));
        }
        filterChain.doFilter(request, response);
    }

}
