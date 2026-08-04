package in.strike.FilterDemoApplication.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DummyFilter implements Filter{

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterchain) throws IOException, ServletException{

        HttpServletRequest httpRequest= (HttpServletRequest)request;
        HttpServletResponse httpResponse=(HttpServletResponse)response;

        String uri=httpRequest.getRequestURI();

        if(uri.startsWith("/api/*")){
            filterchain.doFilter(httpRequest, httpResponse);
        }

        System.out.println("Dummy filter called");

        filterchain.doFilter(httpRequest, httpResponse);

    }



    
}
