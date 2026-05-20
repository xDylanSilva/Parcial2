package com.example.Punto2;

import com.example.Punto1.Reporte;

public class PieConFechaDecorator extends ReporteDecorator {

    public PieConFechaDecorator(Reporte reporte, String contenido) {
        super(reporte, contenido);
    }

    @Override
    public String getContenido(){
        return this.reporte.getContenido() + this.contenido;
    }

    @Override
    public String toString(){
        return  this.reporte.toString() + "\n" + this.contenido;
    }
}
