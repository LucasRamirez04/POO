package models;



import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Cetecom
 */
public class Lugar {
    private String idLugar, nombre;
    private ArrayList<Evento> eventosDisponibles = new ArrayList<>();

    public Lugar() {
    }

    public Lugar(String idLugar, String nombre) {
        this.idLugar = idLugar;
        this.nombre = nombre;
    }

    public String getIdLugar() {
        return idLugar;
    }

    public void setIdLugar(String idLugar) {
        this.idLugar = idLugar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Evento> getEventosDisponibles() {
        return eventosDisponibles;
    }

    public void setEventosDisponibles(ArrayList<Evento> eventosDisponibles) {
        this.eventosDisponibles = eventosDisponibles;
    }

    @Override
    public String toString() {
        return "Lugar{" + "idLugar=" + idLugar + ", nombre=" + nombre + ", eventosDisponibles=" + eventosDisponibles + '}';
    }
    
    public void agregarEvento(Evento evento){
        this.eventosDisponibles.add(evento);
    }
    public void eliminarEvento(Evento evento){
        this.eventosDisponibles.remove(evento);
    }
}
