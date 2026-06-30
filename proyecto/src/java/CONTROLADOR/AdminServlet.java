/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package CONTROLADOR;

import DAO.UsuarioDAO;
import DAO.PedidoDAO;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminServlet")

public class AdminServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion.equals("eliminar")) {

            int id = Integer.parseInt(request.getParameter("id"));

            UsuarioDAO dao = new UsuarioDAO();

            dao.eliminarUsuario(id);
        }

        if (accion.equals("asignar")) {

            int idPedido = Integer.parseInt(request.getParameter("idPedido"));

            int idRepartidor = Integer.parseInt(request.getParameter("idRepartidor"));

            PedidoDAO dao = new PedidoDAO();

            dao.asignarRepartidor(idPedido, idRepartidor);
        }

        response.sendRedirect("dashboardAdmin.jsp");
    }
}