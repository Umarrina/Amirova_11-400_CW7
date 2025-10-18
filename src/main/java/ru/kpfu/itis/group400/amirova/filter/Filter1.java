package ru.kpfu.itis.group400.amirova.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

@WebFilter(urlPatterns = "/*", filterName = "Filter1")
public class Filter1 implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) request;
        System.out.println(httpReq.getMethod() + " " +  httpReq.getRequestURI());
        chain.doFilter(request, response);
        System.out.println("Redirect to " + httpReq.getRequestURI());

    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
