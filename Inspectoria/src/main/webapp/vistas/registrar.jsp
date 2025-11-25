<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css" rel="stylesheet" />
    <title>Registrar desregulación</title>
</head>

<body class="bg-light">
<div class="container mt-4">

    <h3 class="fw-bold mb-3">Registrar nuevo caso</h3>

    <form class="row g-3 bg-white p-4 rounded shadow-sm"
          action="${pageContext.request.contextPath}/ControladorDesregulaciones"
          method="post">

        <input type="hidden" name="accion" value="GuardarRegistro"/>

        <div class="col-md-4">
            <label class="form-label">ID Alumno</label>
            <select class="form-select" name="idAlumno" id="buscadorAlumnos" required>
                <option value="">Buscar...</option>
                <c:forEach var="a" items="${listaAlumnos}">
                    <option value="${a.idAlumno}">
                        ${a.nombres} ${a.apellidos} - (RUT: ${a.rut})
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="col-md-4">
            <label class="form-label">ID Funcionario</label>
            <input type="number" class="form-control" name="idFuncionario" required>
        </div>

        <div class="col-md-4">
            <label class="form-label">ID Causa (opcional)</label>
            <input type="number" class="form-control" name="idCausa"
                   placeholder="Ej: 1, 2, 3...">
            <div class="form-text">
                Puedes revisar los IDs en “Catálogo de causas”.
            </div>
        </div>

        <div class="col-md-4">
            <label class="form-label">Fecha y hora</label>
            <input type="datetime-local" class="form-control" name="fechaHora" required>
        </div>

        <div class="col-md-4">
            <label class="form-label">Lugar</label>
            <select class="form-select" name="lugar" required>
                <option value="Dentro del aula">Dentro del aula</option>
                <option value="Fuera del aula">Fuera del aula</option>
            </select>
        </div>

        <div class="col-md-4">
            <label class="form-label">Sububicación</label>
            <input type="text" class="form-control" name="sububicacion"
                   placeholder="Ej: Patio, Pasillo, Laboratorio...">
        </div>

        <div class="col-md-12">
            <label class="form-label">Descripción del hecho</label>
            <textarea class="form-control" name="descripcion" rows="4"
                      placeholder="Describe lo ocurrido..."></textarea>
        </div>

        <div class="col-md-12">
            <label class="form-label">Evidencia (ruta o nombre de archivo)</label>
            <input type="text" class="form-control" name="evidencia"
                   placeholder="Ej: foto1.jpg, carpeta/evidencia.pdf">
        </div>

        <div class="col-12 d-flex gap-2 mt-2">
            <button class="btn btn-success">Guardar caso</button>
            <a class="btn btn-outline-secondary"
               href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio">
                Cancelar
            </a>
        </div>

    </form>
</div>

<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>

<script>
    $(document).ready(function() {
        $('#buscadorAlumnos').select2({
            placeholder: "Buscar alumno por nombre o RUT...",
            allowClear: true,
            width: '100%'
        });
    });
</script>

</body>
</html>