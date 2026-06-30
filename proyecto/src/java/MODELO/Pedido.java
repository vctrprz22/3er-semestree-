/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODELO;

/**
 *
 * @author perez
 */
public class Pedido implements Comparable<Pedido> {

    public int idPedido;
    public String descripcion;
    public String direccion;
    public int prioridad;
    public String estado;
    public String fechaPedido;
    public int clienteId;
    public int repartidorId;

    public Pedido() {
    }

    public Pedido(int idPedido, String descripcion, String direccion, int prioridad,
                  String estado, String fechaPedido, int clienteId, int repartidorId) {

        this.idPedido = idPedido;
        this.descripcion = descripcion;
        this.direccion = direccion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.fechaPedido = fechaPedido;
        this.clienteId = clienteId;
        this.repartidorId = repartidorId;
    }

    @Override
    public int compareTo(Pedido otro) {
        return Integer.compare(this.prioridad, otro.prioridad);
    }
}