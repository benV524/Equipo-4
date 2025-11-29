package controlador;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import modelo.Usuario;
import modelo.ExcepcionPersonalizada;

@WebServlet(name = "ControladorLogin", urlPatterns = {"/ControladorLogin"})
public class ControladorLogin extends HttpServlet {

    private final String urlIndex = "index.jsp";
    private final String urlLogin = "login.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Siempre enviar al login si entran por GET
        RequestDispatcher vista = request.getRequestDispatcher(urlLogin);
        vista.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        String url = urlLogin;

        try {

            if (action != null && action.equalsIgnoreCase("Verificar")) {

                String usuario = request.getParameter("user");
                String password = request.getParameter("password");

                Usuario modelo = new Usuario();
                modelo.setUsuario(usuario);
                modelo.setPass(password);

                Usuario u = null;

                try {
                    // *** AQUÍ SE CAPTURA TU EXCEPCIÓN PERSONALIZADA ***
                    u = modelo.obtenerUsuario(usuario, password);

                } catch (ExcepcionPersonalizada ex) {
                    request.setAttribute("alertaMensaje", ex.getMessage());
                    RequestDispatcher vista = request.getRequestDispatcher(urlLogin);
                    vista.forward(request, response);
                    return;
                }

                if (u != null) {
                    HttpSession sesion = request.getSession();
                    sesion.setAttribute("usuarioLogeado", u);

                    request.setAttribute("alertaMensaje", "Inicio correctamente la sesión");
                    url = urlIndex;

                } else {
                    request.setAttribute("alertaMensaje", "Credenciales incorrectas");
                    url = urlLogin;
                }
            }

        } catch (Exception ex) {
            request.setAttribute("alertaMensaje", "Error inesperado: " + ex.getMessage());
            url = urlLogin;
        }

        RequestDispatcher vista = request.getRequestDispatcher(url);
        vista.forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controlador de Login";
    }
}
