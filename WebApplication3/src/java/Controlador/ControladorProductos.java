package Controlador;

import Modelo.ManejoProductos;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ControladorProductos extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ManejoProductos modelo = new ManejoProductos();

        String codigo = request.getParameter("codigo");
        String nombre = request.getParameter("nombre");
        String precio = request.getParameter("precio");
        String cantidad = request.getParameter("cantidad");

        if (codigo != null) {

            modelo.IngresaProducto(codigo, nombre, precio, cantidad);

        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html>");

        out.println("<head>");
        out.println("<title>PRODUCTOS</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<div>PRODUCTOS ALMACENADOS</div>");

        out.println("<br>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<td>CODIGO</td>");
        out.println("<td>NOMBRE</td>");
        out.println("<td>PRECIO</td>");
        out.println("<td>CANTIDAD</td>");
        out.println("</tr>");

        out.println(modelo.ConsultaProductos());

        out.println("</table>");

        out.println("<br><br>");

        out.println("<a href='index.html'>REGRESAR</a>");

        out.println("</body>");

        out.println("</html>");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);

    }
}