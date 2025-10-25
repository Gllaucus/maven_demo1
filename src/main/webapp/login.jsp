<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="loginServlet" method="post">
    <h1>登录系统</h1>
    <div id="errorMsg">${login_msg} ${register_msg}</div>
    用户名：<input name="username" type="text" value="${cookie.username.value}"><br>
    密码：<input name="password" type="password" value="${cookie.password.value}"><br>
    记住账号：<input name="remember" type="checkbox" value="1"><br>
    <input value="登录" type="submit">
    <!--这里提前写了一下注册的跳转链接，后面我们会把这个页面也写完-->
    <a href="register.jsp">没有账号？</a>
</form>
</body>
</html>