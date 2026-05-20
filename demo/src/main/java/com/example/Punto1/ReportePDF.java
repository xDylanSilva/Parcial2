package com.example.Punto1;

public class ReportePDF extends Reporte  {

    @Override
    public String toString(){
        return "PDF report: " + this.contenido;
    }

}
