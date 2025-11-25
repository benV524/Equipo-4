<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <title>Desregulaciones - Sección</title>
</head>
<body class="bg-light">

<div class="container mt-4">
    <div class="text-center mb-4">
        <h2 class="fw-bold">Sección Desregulaciones</h2>
        <p class="text-muted">Módulo para registrar, consultar y cerrar casos.</p>
    </div>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <div class="alert alert-danger"><%= error %></div>
    <% } %>

    <div class="d-flex flex-wrap gap-2 justify-content-center">
        <a class="btn btn-primary btn-lg"
           href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Bandeja">
            Bandeja de casos
        </a>

        <a class="btn btn-success btn-lg"
           href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Registrar">
            Registrar desregulación
        </a>

        <a class="btn btn-warning btn-lg text-white"
           href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Indicadores">
            Catálogo de indicadores
        </a>

        <a class="btn btn-danger btn-lg"
           href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Causas">
            Catálogo de causas
        </a>

        <a class="btn btn-outline-secondary btn-lg"
           href="${pageContext.request.contextPath}/index.jsp">
            Volver al inicio
        </a>
    </div>
</div>

</body>
</html>
