package DAO;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import MODELO.Usuario;
import MODELO.Cliente;
import MODELO.Repartidor;
import MODELO.Administrador;

public class UsuarioDAO {

    public Usuario login(String correo, String password) {
        Usuario usuario = null;

        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM usuarios WHERE correo = ? AND password = ? AND estado = 'ACTIVO'";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, correo);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String correoBD = rs.getString("correo");
                String passwordBD = rs.getString("password");
                String rol = rs.getString("rol");
                String estado = rs.getString("estado");

                if (rol.equals("ADMIN")) {
                    usuario = new Administrador(id, nombre, correoBD, passwordBD, estado);
                } else if (rol.equals("CLIENTE")) {
                    usuario = new Cliente(id, nombre, correoBD, passwordBD, estado);
                } else if (rol.equals("REPARTIDOR")) {
                    usuario = new Repartidor(id, nombre, correoBD, passwordBD, estado);
                }
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
        }

        return usuario;
    }

    public boolean registrarUsuario(String nombre, String correo, String password, String rol) {
        boolean resultado = false;

        try {
            Connection con = Conexion.conectar();

            String sql = "INSERT INTO usuarios(nombre, correo, password, rol, estado) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, password);
            ps.setString(4, rol);
            ps.setString(5, "ACTIVO");

            int filas = ps.executeUpdate();

            if (filas > 0) {
                resultado = true;
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
        }

        return resultado;
    }

    public ArrayList<Usuario> listarUsuarios() {
        ArrayList<Usuario> lista = new ArrayList<Usuario>();

        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM usuarios ORDER BY id_usuario";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String password = rs.getString("password");
                String rol = rs.getString("rol");
                String estado = rs.getString("estado");

                Usuario usuario = new Usuario(id, nombre, correo, password, rol, estado);
                lista.add(usuario);
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }

    public ArrayList<Usuario> listarRepartidores() {
        ArrayList<Usuario> lista = new ArrayList<Usuario>();

        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM usuarios WHERE rol = 'REPARTIDOR' AND estado = 'ACTIVO'";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Repartidor(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("password"),
                    rs.getString("estado")
                );

                lista.add(usuario);
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al listar repartidores: " + e.getMessage());
        }

        return lista;
    }

    public boolean eliminarUsuario(int id) {
        boolean resultado = false;

        try {
            Connection con = Conexion.conectar();

            String sql = "UPDATE usuarios SET estado = 'INACTIVO' WHERE id_usuario = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                resultado = true;
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }

        return resultado;
    }

    public Usuario buscarPorId(int idBuscar) {
        Usuario usuario = null;

        try {
            Connection con = Conexion.conectar();

            String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, idBuscar);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("password"),
                    rs.getString("rol"),
                    rs.getString("estado")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }

        return usuario;
    }
}