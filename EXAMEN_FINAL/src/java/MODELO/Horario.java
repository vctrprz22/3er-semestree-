/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */

public class Horario {

    public int horario;
    public String nombreCurso;
    public String horaInicio;
    public String horaFin;
    public String salon;
    public String diaSemana;

    public Horario() {
    }

    public Horario(int horario, String nombreCurso, String horaInicio, String horaFin, String salon, String diaSemana) {
        this.horario = horario;
        this.nombreCurso = nombreCurso;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.salon = salon;
        this.diaSemana = diaSemana;
    }
}
