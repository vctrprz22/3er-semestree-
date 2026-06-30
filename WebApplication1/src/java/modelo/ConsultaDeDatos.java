/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author perez
 */
public class ConsultaDeDatos {
   ConsultaDeDatos modelo = new ConsultaDeDatos();

String dpi = request.getParameter("dpi");
String telefono = request.getParameter("telefono");

String resultado = modelo.ValidarUsuario1(dpi, telefono);

if (resultado.equals("ok")) {
    response.sendRedirect("LoginCorrecto.html");
} else {
    response.sendRedirect("index.html");
} 
public String ValidarUsuario1(String dpi, String telefono) {
    String consulta;
    ConexionBDD conexion = new ConexionBDD();

    consulta = "select * from usuarios where dpi = '" + dpi +
               "' and telefono = '" + telefono + "'";

    System.out.println(consulta);

    Connection con = conexion.conectar();

    try {
        Statement cn = con.createStatement();

        ResultSet rs = cn.executeQuery(consulta);

        while (rs.next()) {
            return "ok";
        }

    } catch (SQLException ex) {
        Logger.getLogger(ConsultaDeDatos.class.getName()).log(Level.SEVERE, null, ex);
    }

    return "no";
}
}
