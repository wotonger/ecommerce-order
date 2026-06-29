<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>系统错误</title>
    <style>
        body { font-family: "Microsoft YaHei", sans-serif; background: #f0f2f5; display: flex; justify-content: center; align-items: center; min-height: 100vh; }
        .error-box { background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); padding: 40px; max-width: 500px; text-align: center; }
        h1 { color: #e74c3c; margin-bottom: 15px; }
        .msg { color: #666; line-height: 1.8; font-size: 14px; }
        .back { display: inline-block; margin-top: 20px; color: #667eea; text-decoration: none; }
    </style>
</head>
<body>
    <div class="error-box">
        <h1>⚠ 系统错误</h1>
        <div class="msg">
            <p><strong>错误信息：</strong>${error}</p>
            <p style="margin-top:10px; color:#999;">请检查数据库连接配置是否正确，确保MySQL和MongoDB服务已启动。</p>
        </div>
        <a href="index.jsp" class="back">← 返回首页</a>
    </div>
</body>
</html>
