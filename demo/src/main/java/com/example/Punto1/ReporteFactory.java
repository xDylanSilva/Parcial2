package com.example.Punto1;

public class ReporteFactory {

    Reporte reporte;

    public Reporte crearReporte(String tipo, String contenido){

        if(tipo == "PDF")
            reporte = new ReportePDF();
        else if(tipo == "HTML")
            reporte = new ReporteHTML();
        else if(tipo == "Excel")
            reporte = new ReporteExcel();
        else{
            reporte = null;
        }

        reporte.generarContenido(contenido);
        return reporte;
    }

    public String enviarReporte(){

        return reporte.toString();
    }

}
