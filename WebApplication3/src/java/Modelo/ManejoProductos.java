package Modelo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ManejoProductos {

    public void IngresaProducto(String codigo, String nombre, String precio, String cantidad) {

        String consulta;

        ConexionBDD conexion = new ConexionBDD();

        consulta = "insert into productos values (" + codigo + ", '"
                + nombre + "', " + precio + ", " + cantidad + ")";

        System.out.println(consulta);

        try {

            Connection con = conexion.conectar();

            Statement cn = con.createStatement();

            cn.executeUpdate(consulta);

            con.close();

        } catch (SQLException ex) {

            System.out.println("Error: " + ex);

        }
    }

    public String ConsultaProductos() {

        String datos = "";

        String consulta = "select * from productos order by codigo";

        ConexionBDD conexion = new ConexionBDD();

        try {

            Connection con = conexion.conectar();

            Statement cn = con.createStatement();

            ResultSet rs = cn.executeQuery(consulta);

            while (rs.next()) {

                datos = datos + "<tr>";

                datos = datos + "<td>" + rs.getString("codigo") + "</td>";

                datos = datos + "<td>" + rs.getString("nombre") + "</td>";

                datos = datos + "<td>" + rs.getString("precio") + "</td>";

                datos = datos + "<td>" + rs.getString("cantidad") + "</td>";

                datos = datos + "</tr>";
            }

            con.close();

        } catch (SQLException ex) {

            System.out.println("Error: " + ex);

        }

        return datos;
    }
}