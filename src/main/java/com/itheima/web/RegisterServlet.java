package com.itheima.web;

import com.itheima.pojo.User;
import com.itheima.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取客户输入的用户名和密码
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        //多获取一个用户输入的验证码
        String checkCode = request.getParameter("checkCode");
        //封装成一个User
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        //从Session中获取验证码
        HttpSession session = request.getSession();
        String checkCodeGen = (String) session.getAttribute("checkCodeGen");
        //如果验证码不一致或者为空
        if (checkCode == null || !checkCode.equalsIgnoreCase(checkCodeGen)) {
            //将错误信息存储到request域中
            request.setAttribute("checkCode_msg", "验证码输入错误");
            //同时跳转至注册页面
            request.getRequestDispatcher("register.jsp").forward(request, response);
            //不允许注册，结束本次操作
            return;
        }
        //注册账号，用flag来接收是否注册成功
        boolean flag = userService.register(user);
        if (flag) {
            //如果成功注册，将注册成功的提示存入request域中，随后跳转到登录页面
            request.setAttribute("register_msg", "注册成功请登录");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            //如果注册失败，就是用户名重复了，将错误信息存入request域中，并返回注册页面
            request.setAttribute("register_msg", "用户名已存在");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}