<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!-- Bootstrap -->
        <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" type="text/css"/>
        <title>Desregulaciones - Sección</title>
    </head>
    <body class="bg-light">

        <div class="container mt-5">
            <h3 class="mb-4 text-center">Sección Desregulaciones</h3>

            <div class="d-grid gap-3 col-8 mx-auto">

                <a class="btn btn-primary btn-lg"
                   href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Bandeja">
                    Bandeja de casos
                </a>

                <a class="btn btn-success btn-lg"
                   href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Registrar">
                    Registrar desregulación
                </a>

                <a class="btn btn-warning btn-lg"
                   href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Indicadores">
                    Catálogo de indicadores
                </a>

                <a class="btn btn-danger btn-lg"
                   href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Causas">
                    Catálogo de causas
                </a>

                <a class="btn btn-secondary btn-lg"
                   href="${pageContext.request.contextPath}/index.jsp">
                    Volver al inicio
                </a>

            </div>
        </div>

    </body>
</html>
