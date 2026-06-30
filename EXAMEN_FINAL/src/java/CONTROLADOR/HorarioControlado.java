/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package CONTROLADOR;

import MODELO.Horario;
import MODELO.HorarioModelo;
import MODELO.TablaHashHorario;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author perez
 */
@WebServlet(name = "HorarioControlado", urlPatterns = {"/HorarioControlado"})
public class HorarioControlado extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
   HorarioModelo modelo = new HorarioModelo();

    TablaHashHorario hash = new TablaHashHorario();

    @Override
    public void init() throws ServletException {

        ArrayList<Horario> lista = modelo.listar();

        for (Horario h : lista) {
            hash.insertar(h);
        }
    }

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "mostrar";
        }

        if (accion.equals("crear")) {

            int horario = Integer.parseInt(request.getParameter("horario"));

            String nombreCurso = request.getParameter("nombreCurso");
            String horaInicio = request.getParameter("horaInicio");
            String horaFin = request.getParameter("horaFin");
            String salon = request.getParameter("salon");
            String diaSemana = request.getParameter("diaSemana");

            Horario h = new Horario(
                    horario,
                    nombreCurso,
                    horaInicio,
                    horaFin,
                    salon,
                    diaSemana
            );

            modelo.crear(h);

            hash.insertar(h);

            response.sendRedirect("HorarioControlado");

            return;
        }

        if (accion.equals("eliminar")) {

            int horario = Integer.parseInt(request.getParameter("horario"));

            modelo.eliminar(horario);

            hash.eliminar(horario);

            response.sendRedirect("HorarioControlado");

            return;
        }

        if (accion.equals("actualizar")) {

            int horario = Integer.parseInt(request.getParameter("horario"));

            String nombreCurso = request.getParameter("nombreCurso");
            String horaInicio = request.getParameter("horaInicio");
            String horaFin = request.getParameter("horaFin");
            String salon = request.getParameter("salon");
            String diaSemana = request.getParameter("diaSemana");

            Horario h = new Horario(
                    horario,
                    nombreCurso,
                    horaInicio,
                    horaFin,
                    salon,
                    diaSemana
            );

            modelo.editar(h);

            hash.editar(h);

            response.sendRedirect("HorarioControlado");

            return;
        }

        PrintWriter out = response.getWriter();

        if (accion.equals("editar")) {

            int horario = Integer.parseInt(request.getParameter("horario"));

            Horario h = hash.buscar(horario);

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Editar</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h1>Editar Horario</h1>");

            out.println("<form action='HorarioControlado' method='post'>");

            out.println("<input type='hidden' name='accion' value='actualizar'>");

            out.println("Horario:");
            out.println("<input type='number' name='horario' value='" + h.horario + "' readonly>");
            out.println("<br><br>");

            out.println("Nombre Curso:");
            out.println("<input type='text' name='nombreCurso' value='" + h.nombreCurso + "'>");
            out.println("<br><br>");

            out.println("Hora Inicio:");
            out.println("<input type='text' name='horaInicio' value='" + h.horaInicio + "'>");
            out.println("<br><br>");

            out.println("Hora Fin:");
            out.println("<input type='text' name='horaFin' value='" + h.horaFin + "'>");
            out.println("<br><br>");

            out.println("Salon:");
            out.println("<input type='text' name='salon' value='" + h.salon + "'>");
            out.println("<br><br>");

            out.println("Dia Semana:");
            out.println("<input type='text' name='diaSemana' value='" + h.diaSemana + "'>");
            out.println("<br><br>");

            out.println("<input type='submit' value='Actualizar'>");

            out.println("</form>");

            out.println("<br>");

            out.println("<a href='HorarioControlado'>Regresar</a>");

            out.println("</body>");
            out.println("</html>");

            return;
        }

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Tabla Hash</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h1>Datos de la Tabla Hash</h1>");

        out.println("<a href='index.html'>Regresar</a>");

        out.println("<br><br>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<th>Posicion</th>");
        out.println("<th>Horario</th>");
        out.println("<th>Curso</th>");
        out.println("<th>Hora Inicio</th>");
        out.println("<th>Hora Fin</th>");
        out.println("<th>Salon</th>");
        out.println("<th>Dia</th>");
        out.println("<th>Acciones</th>");
        out.println("</tr>");

        for (int i = 0; i < hash.tabla.length; i++) {

            Horario h = hash.tabla[i];

            if (h != null) {

                out.println("<tr>");

                out.println("<td>" + i + "</td>");
                out.println("<td>" + h.horario + "</td>");
                out.println("<td>" + h.nombreCurso + "</td>");
                out.println("<td>" + h.horaInicio + "</td>");
                out.println("<td>" + h.horaFin + "</td>");
                out.println("<td>" + h.salon + "</td>");
                out.println("<td>" + h.diaSemana + "</td>");

                out.println("<td>");

                out.println("<a href='HorarioControlado?accion=editar&horario="
                        + h.horario + "'>Editar</a>");

                out.println(" | ");

                out.println("<a href='HorarioControlado?accion=eliminar&horario="
                        + h.horario + "'>Eliminar</a>");

                out.println("</td>");

                out.println("</tr>");
            }
        }

        out.println("</table>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }
}