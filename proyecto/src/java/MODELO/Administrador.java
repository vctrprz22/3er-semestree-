/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */
public class Administrador extends Usuario {

    public Administrador() {
    }

    public Administrador(int id, String nombre, String correo, String password, String estado) {
        super(id, nombre, correo, password, "ADMIN", estado);
    }
}
