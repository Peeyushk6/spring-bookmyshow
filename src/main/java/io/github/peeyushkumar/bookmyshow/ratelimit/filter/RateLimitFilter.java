package io.github.peeyushkumar.bookmyshow.ratelimit.filter;

import io.github.peeyushkumar.bookmyshow.ratelimit.service.RateLimiterService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimiterService rateLimiterService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

//        getRemoteAddr() often returns the proxy's IP instead of the real client's IP.
        String clientIp = request.getRemoteAddr();

        boolean allowed = rateLimiterService.allowRequest(clientIp);

        if(!allowed){
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());

            response.setContentType("application/json");

            response.getWriter().write("""
                    {
                    "status":429,
                    "message":"Too Many Requests"
                    }
                    """);
            return;
        }

        filterChain.doFilter(request,response);
    }


    /*Currently we have:

    String clientIp = request.getRemoteAddr();

    This is fine for local development.

    But in production behind:

    NGINX
    AWS ALB
    Cloudflare
    API Gateway

    getRemoteAddr() often returns the proxy's IP instead of the real client's IP.
    private String getClientIp(HttpServletRequest request) {

        String forwarded = request.getHeader("X-Forwarded-For");

        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }

        return request.getRemoteAddr();
    }*/

}
