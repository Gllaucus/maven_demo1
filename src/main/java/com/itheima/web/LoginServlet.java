package com.itheima.web;

import com.itheima.pojo.User;
import com.itheima.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {
    private UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        //这里要多获取一个复选框的值，在之前的jsp代码中，我将复选框的值设为了"1"
        String remember = request.getParameter("remember");
        User user = userService.login(username, password);
        if (user != null) {
            //当登录成功后，我们再来判断一下复选框选了没
            if ("1".equals(remember)) {
                //创建Cookie对象
                Cookie c_username = new Cookie("username", username);
                //设置一下存活时间为7天，更长也行，随便你
                c_username.setMaxAge(7 * 24 * 60 * 60);
                Cookie c_password = new Cookie("password", password);
                c_password.setMaxAge(7 * 24 * 60 * 60);
                //发送Cookie
                response.addCookie(c_username);
                response.addCookie(c_password);
            }
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("selectAllServlet");
        } else {
            request.setAttribute("login_msg", "用户名或密码错误");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}