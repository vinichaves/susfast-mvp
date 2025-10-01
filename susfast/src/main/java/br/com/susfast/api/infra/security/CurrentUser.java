package br.com.susfast.api.infra.security;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {

    private final HttpServletRequest request;

    public CurrentUser(HttpServletRequest request) {
        this.request = request;
    }

    public String role(){
        Claims c = claims();
        return c != null ? (String)c.get("role") : null;
    }
    public Long patientId(){
        Claims c = claims();
        Object v = c != null ? c.get("patientId") : null;
        return v instanceof Number ? ((Number)v).longValue() : null;
    }
    public Long professionalId(){
        Claims c = claims();
        Object v = c != null ? c.get("professionalId") : null;
        return v instanceof Number ? ((Number)v).longValue() : null;
    }
    private Claims claims(){
        return (Claims) request.getAttribute("claims");
    }
}
