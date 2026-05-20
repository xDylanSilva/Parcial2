package com.example.Punto2;

import com.example.Punto1.Reporte;

public class ReporteDecorator extends Reporte{

    Reporte reporte;

    public ReporteDecorator(Reporte reporte, String contenido){
        this.reporte = reporte;
        this.contenido = contenido;
    }

}
