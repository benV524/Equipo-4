<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet" type="text/css"/>
        <title>Registrar Desregulación</title>
    </head>
    <body class="bg-light">
        <div class="container mt-4">
            <h3 class="mb-3">Registrar nuevo protocolo</h3>

            <form class="row g-3" method="post" enctype="multipart/form-data">
                <div class="col-md-3">
                    <label class="form-label">Curso</label>
                    <select class="form-select" name="curso"></select>
                </div>

                <div class="col-md-3">
                    <label class="form-label">Estudiante</label>
                    <select class="form-select" name="estudiante"></select>
                </div>

                <div class="col-md-3">
                    <label class="form-label">Fecha/Hora</label>
                    <input type="datetime-local" class="form-control" name="fecha">
                </div>

                <div class="col-md-3">
                    <label class="form-label">Lugar</label>
                    <select class="form-select" name="lugar">
                        <option>Dentro del aula</option>
                        <option>Fuera del aula</option>
                    </select>
                </div>

                <div class="col-md-3">
                    <label class="form-label">Sububicación</label>
                    <input type="text" class="form-control" name="sububicacion">
                </div>

                <div class="col-md-3">
                    <label class="form-label">Causa(s)</label>
                    <select multiple class="form-select" name="causas"></select>
                </div>

                <div class="col-md-12">
                    <label class="form-label">Descripción</label>
                    <textarea class="form-control" name="descripcion" rows="4"></textarea>
                </div>

                <div class="col-md-4">
                    <label class="form-label">Evidencias (foto/pdf)</label>
                    <input type="file" class="form-control" name="evidencias" multiple>
                </div>

                <div class="col-md-4">
                    <label class="form-label">Funcionario que vio la situación</label>
                    <input type="text" class="form-control" name="funcionario">
                </div>

                <div class="col-md-12 mt-3">
                    <button type="submit" class="btn btn-success">Guardar</button>
                    <a href="${pageContext.request.contextPath}/ControladorDesregulaciones?accion=Inicio"
                       class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </div>
    </body>
</html>
