package controlador;

import dao.ProtocoloDecDAO;
import modelo.ProtocoloDec;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.*;

public class ControladorDesregulaciones extends HttpServlet {

    private final ProtocoloDecDAO protocoloDAO = new ProtocoloDecDAO() {
        @Override
        public int update(ProtocoloDec p) throws Exception {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        @Override
        public int delete(int id) throws Exception {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    };

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "Inicio";

        String ruta;

        try {
            switch (accion) {

                case "Inicio":
                    ruta = "vistas/desregulaciones.jsp";
                    break;

                case "Bandeja": {
                    ArrayList<ProtocoloDec> lista = protocoloDAO.findAll();
                    request.setAttribute("listaProtocolos", lista);
                    ruta = "vistas/bandeja.jsp";
                    break;
                }

                case "Registrar":
                    ruta = "vistas/registrar.jsp";
                    break;

                case "GuardarRegistro": {
                    int idAlumno = Integer.parseInt(request.getParameter("idAlumno"));
                    int idFuncionario = Integer.parseInt(request.getParameter("idFuncionario"));

                    // idCausa puede venir vacío
                    String idCausaStr = request.getParameter("idCausa");
                    Integer idCausa = null;
                    if (idCausaStr != null && !idCausaStr.trim().isEmpty()) {
                        idCausa = Integer.parseInt(idCausaStr);
                    }

                    String fechaHoraStr = request.getParameter("fechaHora");
                    Timestamp fechaHora = Timestamp.valueOf(fechaHoraStr.replace("T", " ") + ":00");

                    String lugar = request.getParameter("lugar");
                    String sububicacion = request.getParameter("sububicacion");
                    String descripcion = request.getParameter("descripcion");
                    String evidencia = request.getParameter("evidencia");

                    ProtocoloDec p = new ProtocoloDec();
                    p.setIdAlumno(idAlumno);
                    p.setIdFuncionario(idFuncionario);
                    p.setIdCausa(idCausa);
                    p.setFechaHora(fechaHora);
                    p.setLugar(lugar);
                    p.setSububicacion(sububicacion);
                    p.setDescripcion(descripcion);
                    p.setEvidencia(evidencia);
                    p.setEstado("Abierto");
                    p.setResolucion(null);

                    protocoloDAO.create(p);

                    response.sendRedirect("ControladorDesregulaciones?accion=Bandeja");
                    return;
                }

                case "CerrarProtocolo": {
                    int idDec = Integer.parseInt(request.getParameter("id"));
                    String resolucion = request.getParameter("resolucion");
                    if (resolucion == null || resolucion.trim().isEmpty()) {
                        resolucion = "Cerrado sin resolución registrada";
                    }

                    protocoloDAO.cerrarProtocolo(idDec, resolucion);
                    response.sendRedirect("ControladorDesregulaciones?accion=Bandeja");
                    return;
                }

                case "Causas":
                case "Indicadores":   // ambos llevan al mismo catálogo
                    ruta = "vistas/cat-causas.jsp";
                    break;

                default:
                    ruta = "vistas/desregulaciones.jsp";
            }

        } catch (Exception ex) {
            request.setAttribute("error", "Error: " + ex.getMessage());
            ruta = "vistas/desregulaciones.jsp";
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher(ruta);
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doGet(req, resp);
    }
}
