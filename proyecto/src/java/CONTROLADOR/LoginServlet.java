/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package CONTROLADOR;

import DAO.UsuarioDAO;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import MODELO.Usuario;

@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet {
     protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String password = request.getParameter("password");

        UsuarioDAO dao = new UsuarioDAO();

        Usuario usuario = dao.login(correo, password);

        if (usuario != null) {

            HttpSession sesion = request.getSession();

            sesion.setAttribute("usuario", usuario);

            if (usuario.rol.equals("ADMIN")) {

                response.sendRedirect("dashboardAdmin.jsp");

            } else if (usuario.rol.equals("CLIENTE")) {

                response.sendRedirect("dashboardCliente.jsp");

            } else if (usuario.rol.equals("REPARTIDOR")) {

                response.sendRedirect("dashboardRepartidor.jsp");
            }

        } else {

            response.sendRedirect("login.jsp");
        }
    }
}


