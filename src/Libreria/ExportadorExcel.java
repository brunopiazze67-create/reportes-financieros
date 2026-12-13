package Libreria;
public class ExportadorExcel extends ExportadorReporte{ 
    @Override
    public void exportar(DatosVentas datos, String nombreArchivo){
        System.out.println("Generando Reporte Exel: " + nombreArchivo + ".xlsx");
        System.out.println("Ventas Totales: $" + datos.calcularTotal());
    }
}
