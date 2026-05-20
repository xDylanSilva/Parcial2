package com.example;
import com.example.Punto1.Reporte;
import com.example.Punto1.ReporteFactory;
import com.example.Punto2.EncabezadoDecorator;
import com.example.Punto2.MarcaDeAguaDecorator;
import com.example.Punto2.PieConFechaDecorator;
import com.example.Punto3.ConfiguracionSistema;



public class Main {
    public static void main(String[] args) {

        ReporteFactory factory = new ReporteFactory();
        
        Reporte excelReport = null;
        Reporte htmlReport = null;
        Reporte pdfReport = null;

        ConfiguracionSistema sistema = ConfiguracionSistema.getInstance("Users/Estudiantes", "PDF", true);
        

        System.out.println("=============================Punto1=============================\n");

        htmlReport = factory.crearReporte("HTML", "Este es un reporte hecho desde HTML");

        System.out.println(htmlReport.enviarReporte());

        excelReport = factory.crearReporte("Excel", "Esta es una hoja de calculos hecha desde Excel");

        System.out.println(excelReport.enviarReporte());

        pdfReport = factory.crearReporte("PDF", "Hola soy un reporte en formato pdf");

        System.out.println(pdfReport.toString());

        System.out.println("\n=============================Punto2=============================\n");

        pdfReport = new EncabezadoDecorator
            (new MarcaDeAguaDecorator(pdfReport, "Google"), "Primordiales en las Empresas");
        
        System.out.println(pdfReport.toString()+ "\n");

        htmlReport = new EncabezadoDecorator
            (new PieConFechaDecorator(htmlReport, "20/05/2026"), "FrontEnd y sus frameworks");

        System.out.println(htmlReport.toString());

        System.out.println("\n=============================Punto3=============================\n");

        System.out.println("Configuración inicial \n" + sistema.getDirectorioSalida() + "\n"
        + sistema.getFormatoPorDefecto() + "\n" + sistema.isMostrarMarcaDeAgua() + "\n");
        
        System.out.println("Reporte usando la configuración del sistema:");

        System.out.println(sistema.generarReporteGenerico());

        System.out.println("\nIntento de reset con Singleton (Falla porque ya hay una instancia y se deben usar setters)\n");

        ConfiguracionSistema resetSistema = ConfiguracionSistema.getInstance(" ", " ", false);

        System.out.println("Reset configuracion \n" + resetSistema.getDirectorioSalida() + "\n"
        + resetSistema.getFormatoPorDefecto() + "\n" + resetSistema.isMostrarMarcaDeAgua() + "\n");

    }
}