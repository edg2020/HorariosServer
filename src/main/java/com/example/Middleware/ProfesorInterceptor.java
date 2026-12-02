package com.example.Middleware;

import com.example.Security.UserSession;
import com.example.Security.UserSessionContext;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ProfesorInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) throws Exception {
        UserSession userSession = UserSessionContext.get();

        if (
                userSession == null ||
                userSession.isAuthenticated() &&
                !"profesor".equals(userSession.getRole())
        ) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        return true;
    }
}