package pe.edu.ec01.cliente;

import pe.edu.ec01.service.Bicicleta;
import pe.edu.ec01.service.BicicletaService;
import pe.edu.ec01.service.BicicletaService_Service;

import java.util.List;
import java.util.Scanner;

public class MainClienteBicicleta {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Ingrese el stock máximo: ");
            int stock = sc.nextInt();

            BicicletaService_Service servicio = new BicicletaService_Service();

            BicicletaService port = servicio.getBicicletaServicePort();

            List<Bicicleta> lista = port.buscarPorStock(stock);

            System.out.println("\n===== BICICLETAS CON STOCK <= " + stock + " =====");
            for (Bicicleta b : lista) {
                System.out.println("ID: " + b.getIdBici());
                System.out.println("Código: " + b.getCodigoBici());
                System.out.println("Nombre: " + b.getNombreBici());
                System.out.println("Stock: " + b.getStock());
                System.out.println("----------------------------");
            }

            if (lista.isEmpty()) {
                System.out.println("No hay bicicletas con ese stock o menor.");
            }

        } catch (Exception e) {
            System.out.println("❌ Error al consumir el servicio: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
