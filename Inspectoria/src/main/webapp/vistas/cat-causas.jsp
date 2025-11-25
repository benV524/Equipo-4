<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="servicios.FactoriaServiciosImpl"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <title>Catálogo de causas / indicadores</title>
</head>

<body class="bg-light">
<div class="container mt-4">

    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3 class="fw-bold m-0">Catálogo de causas (e indicadores)</h3>
        <a class="btn btn-outline-secondary"
           href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio">
            Volver
        </a>
    </div>

    <div class="alert alert-info">
        Este catálogo es único. “Indicadores” y “Causas” apuntan acá.
    </div>

    <table class="table table-striped table-bordered bg-white">
        <thead class="table-light">
        <tr>
            <th style="width:100px;">ID</th>
            <th>Nombre causa</th>
        </tr>
        </thead>
        <tbody>

        <%
            Connection con = null;
            PreparedStatement ps = null;
            ResultSet rs = null;

            try {
                con = FactoriaServiciosImpl.getFactoria().getConexionDB().getConexion();
                ps = con.prepareStatement("SELECT id_causa, nombre_causa FROM causa ORDER BY id_causa");
                rs = ps.executeQuery();

                boolean hay = false;
                while (rs.next()) {
                    hay = true;
        %>
                <tr>
                    <td><%= rs.getInt("id_causa") %></td>
                    <td><%= rs.getString("nombre_causa") %></td>
                </tr>
        <%
                }

                if (!hay) {
        %>
                <tr>
                    <td colspan="2" class="text-center text-muted">No hay causas registradas.</td>
                </tr>
        <%
                }
            } catch (Exception e) {
        %>
                <tr>
                    <td colspan="2" class="text-center text-danger">
                        Error cargando causas: <%= e.getMessage() %>
                    </td>
                </tr>
        <%
            } finally {
                try { if (rs != null) rs.close(); } catch(Exception ex) {}
                try { if (ps != null) ps.close(); } catch(Exception ex) {}
                try { if (con != null) con.close(); } catch(Exception ex) {}
            }
        %>

        </tbody>
    </table>

</div>
</body>
</html>
