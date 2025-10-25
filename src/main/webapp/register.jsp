<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="registerServlet" method="post">
    <h1>欢迎注册</h1>
    <div id="errorMsg"> ${checkCode_msg}</div>
    已有账号？<a href="login.jsp">点击登录</a><br>
    用户名：<input name="username" id="username" type="text"><span id="usernameMsg"></span><br>
    <div>${register_msg}</div>
    密码：<input name="password" type="password"><br>
    验证码：<input name="checkCode" type="text">
    <img id="checkCodeImg" src="checkCodeServlet">
    <a href="#" id="checkImg">看不清？</a>
    <input value="注册" type="submit" id="registerBtn">
</form>

<script>
    document.getElementById("checkImg").onclick = function () {
        //路径后面加一个时间戳，能保证生成的图片永远不一样，避免浏览器缓存静态资源
        document.getElementById("checkCodeImg").src = "checkCodeServlet?a" + new Date().getMilliseconds();
    }
    
    // 添加 AJAX 检查用户名功能
    document.getElementById("username").onblur = function() {
        const username = this.value;
        if (username.trim() === "") {
            document.getElementById("usernameMsg").innerHTML = "<span style='color: red;'>用户名不能为空</span>";
            document.getElementById("registerBtn").disabled = true;
            return;
        }
        
        const xhr = new XMLHttpRequest();
        xhr.open("GET", "checkUsernameServlet?username=" + encodeURIComponent(username), true);
        xhr.onreadystatechange = function() {
            if (xhr.readyState === 4) {
                const msgElement = document.getElementById("usernameMsg");
                const registerBtn = document.getElementById("registerBtn");
                
                if (xhr.status === 200) {
                    // 修复比较逻辑，确保正确处理响应
                    const responseText = xhr.responseText.trim();
                    const exists = responseText === "true";
                    
                    if (exists) {
                        msgElement.innerHTML = "<span style='color: red;'>用户名已存在</span>";
                        registerBtn.disabled = true;
                    } else {
                        msgElement.innerHTML = "<span style='color: green;'>用户名可用</span>";
                        registerBtn.disabled = false;
                    }
                } else {
                    // 处理错误情况
                    msgElement.innerHTML = "<span style='color: red;'>检查失败，请重试</span>";
                    registerBtn.disabled = true;
                }
            }
        };
        xhr.send();
    };
    
    // 当用户开始输入时，启用注册按钮
    document.getElementById("username").oninput = function() {
        document.getElementById("registerBtn").disabled = false;
    };
</script>
</body>
</html>