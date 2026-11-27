
package com.example.Config;

import com.example.Middleware.AdminInterceptor;
import com.example.Middleware.AuthInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AdminInterceptor adminInterceptor;
    private final AuthInterceptor authInterceptor;

    public WebConfig(
            AdminInterceptor adminInterceptor,
            AuthInterceptor authInterceptor) {
        this.adminInterceptor = adminInterceptor;
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("http://localhost:*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(adminInterceptor)
                .addPathPatterns(
                        "/api/admin",
                        "/api/admin/**"
                );

        registry.addInterceptor(authInterceptor)
                .addPathPatterns(
                        "/api/usuario",
                        "/api/usuario/**",
                        "/api/solicitud",
                        "/api/solicitud/**",
                        "/api/calendario",
                        "/api/calendario/**"
                );
    }
}