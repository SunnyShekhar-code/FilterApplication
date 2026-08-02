package in.strike.FilterDemoApplication.filter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.nio.charset.StandardCharsets;
import java.rmi.server.ServerCloneException;

import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;
import org.yaml.snakeyaml.reader.StreamReader;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.core.util.BufferRecycler;

// @Component
public class ResponseBodyFilter implements Filter{

    public void doFilter(ServletRequest request,ServletResponse response,FilterChain filterChain)throws IOException,ServletException{

        HttpServletRequest httpRequest=(HttpServletRequest)request;
        HttpServletResponse httpResponse=(HttpServletResponse)response;

        ContentCachingResponseWrapper wrappedResponse=new ContentCachingResponseWrapper(httpResponse);

        

        filterChain.doFilter(httpRequest, wrappedResponse);

        byte [] originalBodyByte= wrappedResponse.getContentAsByteArray();
        String originalBody=new String(originalBodyByte);

        String modifiedBody= """
                {
                    "originalResponse" : %s,
                    "message": "Student Management System"
                }
                """.formatted(originalBody);

        wrappedResponse.resetBuffer();

        wrappedResponse.getWriter().write(modifiedBody);

        wrappedResponse.copyBodyToResponse();




    }
    
}
