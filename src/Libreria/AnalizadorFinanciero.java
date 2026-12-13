package Libreria;
public class AnalizadorFinanciero  {
    
    public DatosVentas procesarVentasMensuales(double[]ventas){
        System.out.println("Analizando "+ventas.length+ " meses de ventas");
        return new DatosVentas(ventas);
    }
   public void generarInforme(ExportadorReporte exportador, DatosVentas datos, String nombreArchivo) {
        if (exportador == null) {
            System.out.println("❌ Error: Se requiere un formato de exportación.");
            return;
        }
        exportador.exportar(datos, nombreArchivo);
        System.out.println("✅ Reporte generado exitosamente.");
    }
}
