package uz.pdp.EduSphere.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import uz.pdp.EduSphere.entity.User;
import uz.pdp.EduSphere.service.AuthService;

import java.io.IOException;
import java.util.Base64;

/**
 Created by: Mehrojbek
 DateTime: 17/06/25 21:28
 **/
@Component
public class JWTFilter extends OncePerRequestFilter {


    private final AuthService authService;
    private final PasswordEncoder passwordEncoder;

    public JWTFilter(AuthService authService, PasswordEncoder passwordEncoder) {
        this.authService = authService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (authorization != null && authorization.startsWith("Basic ")) {
            basicAuth(authorization);
        }

        String parameterAuth = request.getParameter(HttpHeaders.AUTHORIZATION);
        if (parameterAuth != null && parameterAuth.startsWith("Basic ")) {
            basicAuth(parameterAuth);
        }

        filterChain.doFilter(request, response);
    }

    private void basicAuth(String authorization) {

        authorization = authorization.replaceFirst("Basic ", "");

        String usernamePassword = new String(Base64.getDecoder().decode(authorization));

        String[] strings = usernamePassword.split(":");
        String username = strings[0];
        String password = strings[1];

        User user = (User) authService.loadUserByUsername(username);

        boolean matches = passwordEncoder.matches(password, user.getPassword());

        if (matches) {
            SecurityContextHolder.getContext().setAuthentication(
                    new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities())
            );
        }
    }
}
