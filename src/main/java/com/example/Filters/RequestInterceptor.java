package com.example.Filters;

import com.example.Model.Session;
import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import com.example.Service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RequestInterceptor extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            UserSession session = new UserSession();

            String jwt = null;

            String authorization = request.getHeader("Authorization");

            if (authorization != null && authorization.startsWith("Bearer ")) {
                jwt = authorization.substring(7);
            }

            if (jwt != null && !jwt.isBlank()) {
                Session extractedSession = jwtService.verifyAndExtract(jwt);

                if (extractedSession != null) {
                    session.setAuthenticated(true);
                    session.setUsername(extractedSession.getUsername());
                    session.setRole(extractedSession.getRole());
                }
            }

            System.out.println(session.toString());

            UserSessionContext.set(session);

            filterChain.doFilter(request, response);
        } finally {
            UserSessionContext.clear();
        }
    }
}
