package Libreria;
public class ExportadorHTML extends ExportadorReporte{
    
    @Override
    public void exportar(DatosVentas datos, String nombreArchivo){
        System.out.println("Generando Reporte HTML: " + nombreArchivo + ".html");
        System.out.println("Ventas Totales: $" + datos.calcularTotal());
    }
}