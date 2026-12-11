package com.example.login;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.SessionCookieConfig;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(KeycloakLoginApplication.class);
    }

    @Override
    public void onStartup(ServletContext ctx) throws ServletException {
        SessionCookieConfig cookie = ctx.getSessionCookieConfig();
        cookie.setName("sid");
        cookie.setHttpOnly(true);
        cookie.setSecure(Boolean.parseBoolean(System.getenv().getOrDefault("COOKIE_SECURE", "false")));
        ctx.setSessionTimeout(30); // minutes
        super.onStartup(ctx);
    }
}
