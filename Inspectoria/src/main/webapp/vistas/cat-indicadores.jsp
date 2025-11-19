<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" type="text/css"/>
        <title>Catálogo de Indicadores</title>
    </head>
    <body class="bg-light">
        <div class="container mt-4">
            <h3 class="mb-3">Catálogo de indicadores</h3>

            <form class="row g-2 mb-4">
                <div class="col-md-4">
                    <input type="text" class="form-control" name="nombre"
                           placeholder="Nombre del indicador">
                </div>
                <div class="col-md-3">
                    <select class="form-select" name="tipo">
                        <option>Principal</option>
                        <option>Secundario</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100">Agregar</button>
                </div>
            </form>

            <table class="table table-bordered table-hover bg-white">
                <thead class="table-light">
                    <tr>
                        <th>Nombre</th>
                        <th>Tipo</th>
                        <th>Activo</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>
                            <a href="#" class="btn btn-sm btn-warning">Editar</a>
                            <a href="#" class="btn btn-sm btn-danger">Desactivar</a>
                        </td>
                    </tr>
                </tbody>
            </table>

            <a href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio"
               class="btn btn-link mt-3">Volver a Desregulaciones</a>
        </div>
    </body>
</html>
