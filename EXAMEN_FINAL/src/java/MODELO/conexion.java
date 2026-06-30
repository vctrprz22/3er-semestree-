/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

import java.sql.Connection;
import java.sql.DriverManager;


/**
 *
 * @author perez
 */


public class conexion {

    public Connection conectar() {
        Connection con = null;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "USR_EF",
                "url123"
            );

        } catch (Exception e) {
            System.out.println("Error en conexion: " + e);
        }

        return con;
    }
}