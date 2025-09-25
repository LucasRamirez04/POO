/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author Cetecom
 */
public class Cliente {
    private String idCliente,nombre;
    private ArrayList<Reserva> reservasRealizadas = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String idCliente, String nombre) {
        this.idCliente = idCliente;
        this.nombre = nombre;
    }
    
    

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Reserva> getReservasRealizadas() {
        return reservasRealizadas;
    }

    public void setReservasRealizadas(ArrayList<Reserva> reservasRealizadas) {
        this.reservasRealizadas = reservasRealizadas;
    }

    @Override
    public String toString() {
        return "Cliente{" + "idCliente=" + idCliente + ", nombre=" + nombre + ", reservasRealizadas=" + reservasRealizadas + '}';
    }
    public void agregarReservas(Reserva reserva){
        if (this.reservasRealizadas.contains(reserva)) {
            this.reservasRealizadas.add(reserva);
            
        }else{
            System.out.println("No se ha encontrado la reserva ");
        }
    }
    
    public void eliminarReservas(Reserva reserva){
        this.reservasRealizadas.remove(reserva);
    }
}
