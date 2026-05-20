package com.example.Punto2;

import com.example.Punto1.Reporte;

public class EncabezadoDecorator extends ReporteDecorator{

    public EncabezadoDecorator(Reporte reporte, String contenido) {
        super(reporte, contenido);
    }

    @Override
    public String getContenido(){
        return this.reporte.getContenido() + this.contenido;
    }

    @Override
    public String toString(){
        return "Encabezado: " + this.contenido + "\n" +  this.reporte.toString(); 
    }

}
