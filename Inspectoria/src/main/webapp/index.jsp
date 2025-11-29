
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%
    if (session.getAttribute("usuarioLogeado") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" type="text/css"/>
    <title>Inicio - Inspectoria</title>
</head>
<body class="bg-light">
    <div class="container mt-5">
        <h2 class="mb-4">Inspectoria - Inicio</h2>

        <div class="d-grid gap-3 col-6">

            <a class="btn btn-success btn-lg" href="ControladorDesregulaciones?accion=Inicio">
                Desregulaciones
            </a>
        </div>
    </div>
</body>
</html>
