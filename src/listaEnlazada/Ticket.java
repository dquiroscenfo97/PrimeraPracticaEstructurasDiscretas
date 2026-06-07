package listaEnlazada;

import java.time.LocalDateTime;

public class Ticket {

    //Atributos
    private String nombreUsuario;
    private String descripcion;
    private String mensajeResolucion;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaResolucion;
    private byte prioridad;
    private static int cantidad;
    private int id;

    //Métodos
    //Constructor
    public Ticket(String nombreUsuario, String descripcion, byte prioridad){
        this.nombreUsuario = nombreUsuario;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        mensajeResolucion = "";
        fechaCreacion = LocalDateTime.now();
        fechaResolucion = null;
        id = cantidad;
        cantidad ++;
    }

    //Getters
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaResolucion() {
        return fechaResolucion;
    }

    public int getId() {
        return id;
    }

    public byte getPrioridad() {
        return prioridad;
    }

    //Settings
    public void setFechaResolucion(LocalDateTime fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public void setMensajeResolucion(String mensajeResolucion) {
        this.mensajeResolucion = mensajeResolucion;
    }

    public String toString(){
        return  "\nID:" + id + "\nNombre: " + nombreUsuario + "\nDescripcion: " + descripcion  +  "\nFecha de creacion: "
                + fechaCreacion + "\nFecha de resolucion: " + fechaResolucion + "\nPrioridad: " + prioridad
                + "\nRespuesta del administrador: " + mensajeResolucion;
    }
}
