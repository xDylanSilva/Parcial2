package com.example.Punto2;

import com.example.Punto1.Reporte;

public class MarcaDeAguaDecorator extends ReporteDecorator {

    public MarcaDeAguaDecorator(Reporte reporte, String contenido) {
        super(reporte, contenido);
    }

    @Override
    public String getContenido(){
        return this.reporte.getContenido() + this.contenido;
    }

    @Override
    public String toString(){
        // Los parentesis son para distinguir el uso de esta clase aunque se ve feo cumple el propósito de diferenciarse del pie de pagina
        return  this.reporte.toString() + " (" + this.contenido + " marca de agua)";
    }
}
