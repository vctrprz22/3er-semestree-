/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */
public class Usuario {
    public int id;
    public String nombre;
    public String correo;
    public String password;
    public String rol;
    public String estado;

    public Usuario() {
    }

    public Usuario(int id, String nombre, String correo, String password, String rol, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }
}

