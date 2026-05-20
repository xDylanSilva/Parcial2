package com.example.Punto1;

public abstract class Reporte {

    public String contenido;

     public void generarContenido(String contenido) {
       
        this.contenido = contenido;

    }

    public String getContenido(){
        return this.contenido;
    }

    public String enviarReporte(){
        return this.toString();
    }


}
