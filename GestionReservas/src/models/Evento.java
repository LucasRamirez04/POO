/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Cetecom
 */
public class Evento {
    private String idEvento,nombre;
    private LocalDate fecha;
    private ArrayList<Reserva> listaReservas = new ArrayList<>();

    public Evento() {
    }

    public Evento(String idEvento, String nombre, LocalDate fecha) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.fecha = fecha;
    }

    public String getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(String idEvento) {
        this.idEvento = idEvento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public ArrayList<Reserva> getListaReservas() {
        return listaReservas;
    }

    public void setListaReservas(ArrayList<Reserva> listaReservas) {
        this.listaReservas = listaReservas;
    }

    @Override
    public String toString() {
        return "Evento{" + "idEvento=" + idEvento + ", nombre=" + nombre + ", fecha=" + fecha + ", listaReservas=" + listaReservas + '}';
    }
    
    public void agregarReservas(Reserva reserva){
        this.listaReservas.add(reserva);
    }
    
    public void eliminarReservas(Reserva reserva){
        this.listaReservas.remove(reserva);
    }

}
