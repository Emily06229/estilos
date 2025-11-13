<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8"/>
    <title>Login</title>
    <style>
        body { font-family: Arial, sans-serif; display:flex; height:100vh; align-items:center; justify-content:center; background:#f4f4f4; }
        .card { background:white; padding:20px; border-radius:8px; box-shadow:0 2px 8px rgba(0,0,0,0.1); width:320px; }
        input { width:100%; padding:8px; margin:8px 0; box-sizing:border-box; }
        button { width:100%; padding:10px; margin-top:10px; cursor:pointer; }
        .error { color:#d00; font-size:0.9em; }
    </style>
</head>
<body>
<div class="card">
    <h2>Iniciar sesión</h2>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <label for="username">Usuario</label>
        <input id="username" name="username" type="text" required autofocus/>

        <label for="password">Contraseña</label>
        <input id="password" name="password" type="password" required/>

        <button type="submit">Entrar</button>
    </form>
</div>
</body>
</html>
