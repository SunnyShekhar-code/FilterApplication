package in.strike.FilterDemoApplication.filter;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.util.UUID;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(2)
public class LoggingFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException{
        System.out.println("Request entered logging filter");

        HttpServletRequest httpServletRequest= (HttpServletRequest)request;
        HttpServletResponse httpServletResponse=(HttpServletResponse)response;
        
        // System.out.println(httpServletRequest.getMethod()+" "+httpServletRequest.getRequestURI());

       String requestId=UUID.randomUUID().toString();
       httpServletResponse.setHeader("X-Request-Id",requestId );

    //    System.out.println(httpServletRequest.getProtocol() +" "+ httpServletRequest.getRemoteHost()+" "+httpServletRequest.getRemoteUser());

       System.out.println("logging filter called");

       long starttime=System.currentTimeMillis();

       try{
        
        chain.doFilter(request, response);
       }finally{
        System.out.println("Response exiting logging filter");

        long responsetime= System.currentTimeMillis()-starttime;

        System.out.println("Response Time : "+ responsetime);


       }

        
    
    }

}
