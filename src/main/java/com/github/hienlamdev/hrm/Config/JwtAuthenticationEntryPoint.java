package com.github.hienlamdev.hrm.Config;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        // Lấy message lỗi cụ thể được gắn từ Filter (nếu có)
        String customMessage = (String) request.getAttribute("JWT_ERROR");
        if (customMessage == null) {
            customMessage = "Unauthorized: Token không hợp lệ hoặc đã hết hạn";
        }

        // Thiết lập Response Header
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401

        // Dựng Body Response
        Map<String, Object> body = new HashMap<>();
        body.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        body.put("error", "Unauthorized");
        body.put("message", customMessage);
        body.put("path", request.getServletPath());

        // Ghi JSON ra Response Stream
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
