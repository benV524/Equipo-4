<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="modelo.ProtocoloDec"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <title>Bandeja de casos</title>
</head>

<body class="bg-light">
<div class="container mt-4">

    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="fw-bold m-0">Bandeja de casos</h3>
        <div>
            <a class="btn btn-success"
               href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Registrar">
                + Nuevo caso
            </a>
            <a class="btn btn-outline-secondary"
               href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio">
                Volver
            </a>
        </div>
    </div>

    <table class="table table-bordered table-hover bg-white align-middle">
        <thead class="table-light">
        <tr>
            <th>ID</th>
            <th>Alumno</th>
            <th>Funcionario</th>
            <th>Causa</th>
            <th>Fecha/Hora</th>
            <th>Lugar</th>
            <th>Sububicación</th>
            <th>Estado</th>
            <th style="width:220px;">Cerrar</th>
        </tr>
        </thead>

        <tbody>
        <%
            ArrayList<ProtocoloDec> lista =
                    (ArrayList<ProtocoloDec>) request.getAttribute("listaProtocolos");

            if (lista != null && !lista.isEmpty()) {
                for (ProtocoloDec p : lista) {
        %>
            <tr>
                <td><%= p.getIdDec() %></td>
                <td><%= p.getIdAlumno() %></td>
                <td><%= p.getIdFuncionario() %></td>
                <td><%= p.getIdCausa() %></td>
                <td><%= p.getFechaHora() %></td>
                <td><%= p.getLugar() %></td>
                <td><%= p.getSububicacion() == null ? "-" : p.getSububicacion() %></td>
                <td>
                    <span class="badge bg-<%= "Cerrado".equalsIgnoreCase(p.getEstado()) ? "secondary" : "primary" %>">
                        <%= p.getEstado() %>
                    </span>
                </td>

                <td>
                    <% if (!"Cerrado".equalsIgnoreCase(p.getEstado())) { %>
                    <form action="${pageContext.request.contextPath}/ControladorDesregulaciones" method="post" class="d-flex gap-2">
                        <input type="hidden" name="accion" value="CerrarProtocolo"/>
                        <input type="hidden" name="id" value="<%= p.getIdDec() %>"/>
                        <input type="text" name="resolucion" class="form-control form-control-sm"
                               placeholder="Resolución breve">
                        <button class="btn btn-sm btn-warning text-white">Cerrar</button>
                    </form>
                    <% } else { %>
                        <span class="text-muted small">Ya cerrado</span>
                    <% } %>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="9" class="text-center text-muted">
                    No hay casos registrados.
                </td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

</div>
</body>
</html>
