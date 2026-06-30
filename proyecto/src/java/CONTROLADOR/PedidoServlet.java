/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package CONTROLADOR;

import DAO.PedidoDAO;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import jakarta.servlet.http.HttpSession;

import MODELO.Usuario;

@WebServlet("/PedidoServlet")

public class PedidoServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession();

        Usuario usuario = (Usuario) sesion.getAttribute("usuario");

        String descripcion = request.getParameter("descripcion");
        String direccion = request.getParameter("direccion");

        int prioridad = Integer.parseInt(request.getParameter("prioridad"));

        PedidoDAO dao = new PedidoDAO();

        dao.crearPedido(
                descripcion,
                direccion,
                prioridad,
                usuario.id
        );

        response.sendRedirect("dashboardCliente.jsp");
    }
}