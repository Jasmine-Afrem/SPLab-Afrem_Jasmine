package ro.uvt.info.designpatternslab.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(1)
public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 1. Logare înainte de procesare (Chain of Responsibility: pre-processing)
        System.out.println("LOGGING FILTER: Received request " + req.getMethod() + " " + req.getRequestURI());

        // 2. Pasăm responsabilitatea mai departe în lanț (către Controller)
        chain.doFilter(request, response);

        // 3. Logare după procesare (Chain of Responsibility: post-processing)
        System.out.println("LOGGING FILTER: Response status " + res.getStatus());
    }
}