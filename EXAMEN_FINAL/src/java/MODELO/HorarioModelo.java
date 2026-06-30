/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class HorarioModelo {

    conexion cn = new conexion();

    public ArrayList<Horario> listar() {

        ArrayList<Horario> lista = new ArrayList<>();

        try {
            Connection con = cn.conectar();

            String sql = "SELECT * FROM HORARIOS ORDER BY HORARIO";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Horario h = new Horario();

                h.horario = rs.getInt("HORARIO");
                h.nombreCurso = rs.getString("NOMBRE_CURSO");
                h.horaInicio = rs.getString("HORA_INICIO");
                h.horaFin = rs.getString("HORA_FIN");
                h.salon = rs.getString("SALON");
                h.diaSemana = rs.getString("DIA_SEMANA");

                lista.add(h);
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al listar: " + e);
        }

        return lista;
    }

    public void crear(Horario h) {

        try {
            Connection con = cn.conectar();

            String sql = "INSERT INTO HORARIOS "
                    + "(HORARIO, NOMBRE_CURSO, HORA_INICIO, HORA_FIN, SALON, DIA_SEMANA) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, h.horario);
            ps.setString(2, h.nombreCurso);
            ps.setString(3, h.horaInicio);
            ps.setString(4, h.horaFin);
            ps.setString(5, h.salon);
            ps.setString(6, h.diaSemana);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println("Error al crear: " + e);
        }
    }

    public Horario buscar(int horario) {

        Horario h = null;

        try {
            Connection con = cn.conectar();

            String sql = "SELECT * FROM HORARIOS WHERE HORARIO = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, horario);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                h = new Horario();

                h.horario = rs.getInt("HORARIO");
                h.nombreCurso = rs.getString("NOMBRE_CURSO");
                h.horaInicio = rs.getString("HORA_INICIO");
                h.horaFin = rs.getString("HORA_FIN");
                h.salon = rs.getString("SALON");
                h.diaSemana = rs.getString("DIA_SEMANA");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al buscar: " + e);
        }

        return h;
    }

    public void editar(Horario h) {

        try {
            Connection con = cn.conectar();

            String sql = "UPDATE HORARIOS SET "
                    + "NOMBRE_CURSO = ?, "
                    + "HORA_INICIO = ?, "
                    + "HORA_FIN = ?, "
                    + "SALON = ?, "
                    + "DIA_SEMANA = ? "
                    + "WHERE HORARIO = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, h.nombreCurso);
            ps.setString(2, h.horaInicio);
            ps.setString(3, h.horaFin);
            ps.setString(4, h.salon);
            ps.setString(5, h.diaSemana);
            ps.setInt(6, h.horario);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println("Error al editar: " + e);
        }
    }

    public void eliminar(int horario) {

        try {
            Connection con = cn.conectar();

            String sql = "DELETE FROM HORARIOS WHERE HORARIO = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, horario);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e);
        }
    }
}
