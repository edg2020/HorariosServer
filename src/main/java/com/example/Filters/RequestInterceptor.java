package com.example.Filters;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;

@Component
public class RequestInterceptor extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            UserSession session = new UserSession();

            Cookie[] cookies = request.getCookies();

            String username = null;
            String userRole = null;

            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    switch (cookie.getName()) {
                        case "username":
                            username = cookie.getValue();
                            break;
                        case "user_role":
                            userRole = cookie.getValue();
                            break;
                    }
                }
            }

            if (username != null && userRole != null) {
                session.setAuthenticated(true);
                session.setUsername(username);
                session.setRole(userRole);

                System.out.println(username + " -> " + userRole);
            }

            UserSessionContext.set(session);

            filterChain.doFilter(request, response);
        } finally {
            UserSessionContext.clear();
        }
    }
}
