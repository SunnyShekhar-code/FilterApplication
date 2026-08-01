package in.strike.FilterDemoApplication.filter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;
import java.nio.charset.StandardCharsets;
import java.rmi.server.ServerCloneException;

import org.springframework.stereotype.Component;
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

@Component
public class ResponseBodyFilter implements Filter{

    public void doFilter(ServletRequest request,ServletResponse response,FilterChain filterChain)throws IOException,ServletException{

        HttpServletRequest httpRequest=(HttpServletRequest)request;
        HttpServletResponse httpResponse=(HttpServletResponse)response;

        ServletInputStream input=httpRequest.getInputStream();

        StringBuilder sb = new StringBuilder();
        BufferedReader br = new BufferedReader(new InputStreamReader(input));
        String read;

        while ((read=br.readLine()) != null) {
            //System.out.println(read);
            sb.append(read);
        }

        br.close();
        System.out.println(sb.toString());
        System.out.println(input.toString());

        filterChain.doFilter(httpRequest, httpResponse);



    }
    
}
