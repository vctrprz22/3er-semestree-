/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */

public class TablaHashHorario {

    public Horario tabla[] = new Horario[50];

    public int funcionHash(int horario) {

        int posicion = (horario * 7) + 3;

        while (posicion >= tabla.length) {
            posicion = posicion - tabla.length;
        }

        return posicion;
    }

    public void insertar(Horario h) {

        int pos = funcionHash(h.horario);

        while (tabla[pos] != null) {
            pos++;

            if (pos >= tabla.length) {
                pos = 0;
            }
        }

        tabla[pos] = h;
    }

    public Horario buscar(int horario) {

        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != null && tabla[i].horario == horario) {
                return tabla[i];
            }
        }

        return null;
    }

    public void editar(Horario h) {

        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != null && tabla[i].horario == h.horario) {
                tabla[i] = h;
            }
        }
    }

    public void eliminar(int horario) {

        for (int i = 0; i < tabla.length; i++) {
            if (tabla[i] != null && tabla[i].horario == horario) {
                tabla[i] = null;
            }
        }
    }
}
        