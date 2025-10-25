package com.itheima.web.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class LoginFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String[] urls = {"login.jsp","register.jsp","checkCodeServlet","registerServlet","loginServlet"};
        String url = httpRequest.getRequestURL().toString();
        for (String u : urls) {
            if (url.contains(u)){
                chain.doFilter(request,response);
                return;
            }
        }

        HttpSession session = httpRequest.getSession();
        Object user = session.getAttribute("user");
        if (user != null) {
            chain.doFilter(request, response);
        } else {
            httpRequest.setAttribute("login_msg", "您尚未登录");
            httpRequest.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    public void init(FilterConfig config) throws ServletException {
    }

    public void destroy() {
    }
}