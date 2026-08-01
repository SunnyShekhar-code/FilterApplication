package in.strike.FilterDemoApplication.filter;

import java.io.IOException;
import java.util.UUID;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// @Component
public class ResponseHeaderFilter implements Filter{

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) throws IOException, ServletException{

        HttpServletRequest httpRequest=(HttpServletRequest)request;
        HttpServletResponse httpResponse=(HttpServletResponse)response;

        String uuid=UUID.randomUUID().toString();

        long start=System.currentTimeMillis();

        httpResponse.setHeader("X-Request-Id",uuid);
        httpResponse.setStatus(HttpServletResponse.SC_CREATED);
        httpResponse.setHeader("Turn Around Time",""+(System.currentTimeMillis()-start));

        String token=httpRequest.getHeader("token");
        if(token==null || !token.equals("12345")){
            httpResponse.setStatus(401);
            httpResponse.getWriter().write("""
                {
                    "message": "User Unauthorised"
                }
            """);
            return;
        }
       

        filterChain.doFilter(httpRequest, httpResponse);
        long time=System.currentTimeMillis()-start;
         
        System.out.println(System.currentTimeMillis()-start);


    }


    
}
