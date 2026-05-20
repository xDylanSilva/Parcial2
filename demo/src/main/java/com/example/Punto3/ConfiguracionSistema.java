package com.example.Punto3;

import com.example.Punto1.Reporte;
import com.example.Punto1.ReporteFactory;
import com.example.Punto2.MarcaDeAguaDecorator;

public class ConfiguracionSistema {

    ReporteFactory reporteFactory = new ReporteFactory();
    Reporte reporte = null;
    private static ConfiguracionSistema instanceSistema;
    private String directorioSalida;
    private String formatoPorDefecto;
    private boolean mostrarMarcaDeAgua;

    private ConfiguracionSistema(String directorioSalida, String formatoPorDefecto, boolean mostrarMarcaDeAgua){
        this.directorioSalida = directorioSalida;
        this.formatoPorDefecto = formatoPorDefecto;
        this.mostrarMarcaDeAgua = mostrarMarcaDeAgua;
    }

    public static ConfiguracionSistema getInstance(String directorioSalida, String formatoPorDefecto, boolean MostrarMarcaDeAgua){
        if (instanceSistema == null)
            instanceSistema = new ConfiguracionSistema(directorioSalida, formatoPorDefecto, MostrarMarcaDeAgua);
        return instanceSistema;
    }

    public Reporte generarReporteGenerico(){
        reporte = reporteFactory.crearReporte(formatoPorDefecto, "Soy un reporte generico hecho con la configuracion del sistema");
        if(mostrarMarcaDeAgua)
            reporte = new MarcaDeAguaDecorator(reporte, "Empresa generica");
        return reporte;
    }

    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }

    public String getDirectorioSalida() {
        return directorioSalida;
    }

    public boolean isMostrarMarcaDeAgua() {
        return mostrarMarcaDeAgua;
    }

    public void setDirectorioSalida(String directorioSalida) {
        this.directorioSalida = directorioSalida;
    }

    public void setFormatoPorDefecto(String formatoPorDefecto) {
        this.formatoPorDefecto = formatoPorDefecto;
    }

    public void setMostrarMarcaDeAgua(boolean mostrarMarcaDeAgua) {
        this.mostrarMarcaDeAgua = mostrarMarcaDeAgua;
    }
    
    
}
