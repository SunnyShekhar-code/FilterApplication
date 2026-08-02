package in.strike.FilterDemoApplication.filter;

import java.io.BufferedReader;
import java.io.IOException;


import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class RequestFilter implements Filter{

    public void doFilter(ServletRequest request,ServletResponse response,FilterChain filterChain)throws IOException,ServletException{

        HttpServletRequest httpRequest=(HttpServletRequest)request;
        HttpServletResponse httpResponse=(HttpServletResponse)response;


        HttpServletRequestWrapper wrappedRequest=new HttpServletRequestWrapper(httpRequest);

        // byte[] originalRequestByte=wrappedRequest.getInputStream();




        BufferedReader reader= wrappedRequest.getReader();
        StringBuilder body= new StringBuilder();
        String line=reader.readLine();
        while(line!=null){
            body.append(line);
            line=reader.readLine();
        }

        System.out.println(body);

        

        filterChain.doFilter(wrappedRequest, httpResponse);



    }

    
}
