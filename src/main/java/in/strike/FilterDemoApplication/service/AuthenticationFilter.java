package in.strike.FilterDemoApplication.service;

import java.io.IOException;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class AuthenticationFilter implements Filter{

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain var3) throws IOException{

        HttpServletRequest httpServletRequest=(HttpServletRequest)request;
        HttpServletResponse httpServletResponse=(HttpServletResponse)response;

        System.out.println("Authorisation filter called");


        String token=httpServletRequest.getHeader("token");
        String apiKey=httpServletRequest.getHeader("X-api-Key");

        if((token==null || !token.equals("12345")) && (apiKey==null || apiKey.equals("secret@123"))){
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(
                "{\r\n" + //
                                        "    \"message\" : \"Invalid or missing Api Key or Token\"\r\n" + //
                                        "}"
            );
            return;
        }

    }
    
}
