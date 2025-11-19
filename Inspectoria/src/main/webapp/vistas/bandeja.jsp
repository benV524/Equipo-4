<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" type="text/css"/>
        <title>Bandeja de Protocolos</title>
    </head>
    <body class="bg-light">
        <div class="container mt-4">
            <h3 class="mb-3">Bandeja de protocolos</h3>

            <!-- Filtros -->
            <form class="row g-3 mb-4">
                <div class="col-md-3">
                    <label class="form-label">Fecha desde</label>
                    <input type="date" class="form-control">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Fecha hasta</label>
                    <input type="date" class="form-control">
                </div>
                <div class="col-md-3">
                    <label class="form-label">Curso</label>
                    <select class="form-select">
                        <option value="">Todos</option>
                    </select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Estudiante</label>
                    <select class="form-select"></select>
                </div>
                <div class="col-md-3">
                    <label class="form-label">Estado</label>
                    <select class="form-select">
                        <option>Abierto</option>
                        <option>En gestión</option>
                        <option>Cerrado</option>
                        <option>Anulado</option>
                    </select>
                </div>
                <div class="col-md-3 d-flex align-items-end">
                    <button class="btn btn-primary w-100" type="submit">Buscar</button>
                </div>
            </form>

            <!-- Tabla -->
            <table class="table table-bordered table-hover bg-white">
                <thead class="table-light">
                    <tr>
                        <th>Folio</th>
                        <th>Fecha</th>
                        <th>Curso</th>
                        <th>Estudiante</th>
                        <th>Lugar</th>
                        <th>Causa</th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>—</td>
                        <td>
                            <a href="#" class="btn btn-sm btn-primary">Ver</a>
                            <a href="#" class="btn btn-sm btn-secondary">Editar</a>
                            <a href="#" class="btn btn-sm btn-warning">Estado</a>
                            <a href="#" class="btn btn-sm btn-danger">Anular</a>
                        </td>
                    </tr>
                </tbody>
            </table>

            <a href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio"
               class="btn btn-link mt-3">Volver a Desregulaciones</a>
        </div>
    </body>
</html>
