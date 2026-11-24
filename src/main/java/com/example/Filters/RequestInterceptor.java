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

            Cookie[] cookies = request.getCookies();

            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    switch (cookie.getName()) {
                        case "token":
                            Session session_extraida = jwtService.verifyAndExtract(cookie.getValue());

                            if (session_extraida != null) {
                                session.setAuthenticated(true);
                                session.setUsername(session_extraida.getUsername());
                                session.setRole(session_extraida.getRole());
                            }
                    }
                }
            }

            UserSessionContext.set(session);

            filterChain.doFilter(request, response);
        } finally {
            UserSessionContext.clear();
        }
    }
}
