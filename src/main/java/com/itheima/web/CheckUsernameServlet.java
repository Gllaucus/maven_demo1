package com.itheima.web;

import com.itheima.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/checkUsernameServlet")
public class CheckUsernameServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型
        response.setContentType("text/plain;charset=utf-8");
        
        // 获取用户名参数
        String username = request.getParameter("username");
        
        // 检查用户名是否存在
        boolean exists = userService.checkUsernameExists(username);
        
        // 打印调试信息到控制台
        System.out.println("检查用户名: " + username + ", 结果: " + exists);
        
        // 返回结果给前端
        response.getWriter().write(String.valueOf(exists));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}