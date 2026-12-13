package Libreria;
public class ExportadorPDF extends ExportadorReporte {    
    @Override
    public void exportar(DatosVentas datos, String nombreArchivo){
        System.out.println("Generando Reporte PDF: " + nombreArchivo + ".pdf");
        System.out.println("Ventas Totales: $" + datos.calcularTotal());
    }
}
