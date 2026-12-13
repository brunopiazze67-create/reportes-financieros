package Main;
import Libreria.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AnalizadorFinanciero analizador = new AnalizadorFinanciero();
        double[] ventas = {12500, 18300, 9700, 21400, 15600, 18900};

        while (true) {
            System.out.println("\n=== GENERADOR DE REPORTES FINANCIEROS ===");
            System.out.println("1. PDF");
            System.out.println("2. Excel");
            System.out.println("3. HTML");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            int op = sc.nextInt();
            sc.nextLine();

            if (op == 0) break;

            System.out.print("Nombre del archivo: ");
            String nombre = sc.nextLine();

            ExportadorReporte exp = null;
            if (op == 1) exp = new ExportadorPDF();
            else if (op == 2) exp = new ExportadorExcel();
            else if (op == 3) exp = new ExportadorHTML();
            else System.out.println("Opción inválida");

            if (exp != null) {
                DatosVentas datos = analizador.procesarVentasMensuales(ventas);
                analizador.generarInforme(exp, datos, nombre);
            }
        }
        sc.close();
    }
}