package com.itheima.filter;

import com.itheima.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //获取请求路径
        String path = request.getRequestURI();
        //判断是否登录请求，如果包含/login，则为登录请求，放行
        if (path.contains("/login")){
            log.info("登录请求：{}",path);
            filterChain.doFilter(request,response);
            return;
        }

        //如果不是登录请求，则获取请求token
        String token = request.getHeader("token");
        //校验token,如果没有token则返回401错误
        if (token == null || token.isEmpty()){
            log.info("token为空");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//401
            return;
        }
        //如果存在，则校验token，如果token有误，则返回401错误
        try {
            JwtUtils.parseToken(token);
        }catch (Exception e){
            log.info("token有误");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//401
            return;
        }
        //token校验通过，放行
        log.info("token校验通过");
        filterChain.doFilter(request,response);
    }
}
