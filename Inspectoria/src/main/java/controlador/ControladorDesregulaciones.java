package controlador;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ControladorDesregulaciones extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        String ruta;

        if (accion == null) {
            accion = "Inicio";
        }

        switch (accion) {
            case "Inicio":
                ruta = "vistas/desregulaciones.jsp";
                break;
            case "Bandeja":
                ruta = "vistas/bandeja.jsp";
                break;
            case "Registrar":
                ruta = "vistas/registrar.jsp";
                break;
            case "Indicadores":
                ruta = "vistas/cat-indicadores.jsp";
                break;
            case "Causas":
                ruta = "vistas/cat-causas.jsp";
                break;
            default:
                ruta = "vistas/desregulaciones.jsp";
                break;
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(ruta);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
