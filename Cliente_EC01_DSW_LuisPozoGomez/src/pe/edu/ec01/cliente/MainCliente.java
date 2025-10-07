package pe.edu.ec01.cliente;

import pe.edu.ec01.service.Venta;
import pe.edu.ec01.service.VentaService;
import pe.edu.ec01.service.VentaService_Service;  

import java.util.List;

public class MainCliente {
    public static void main(String[] args) {
        try {
         
            VentaService_Service servicio = new VentaService_Service();
           
            VentaService port = servicio.getVentaServicePort();

            List<Venta> lista = port.listarVentas();

            System.out.println("===== LISTA DE VENTAS =====");
            for (Venta v : lista) {
                System.out.println("ID Venta: " + v.getIdVenta());
                System.out.println("Asesor: " + v.getNombreAsesor());
                System.out.println("DNI: " + v.getDniAsesor());
                System.out.println("Código Bicicleta: " + v.getCodigoBici());
                System.out.println("Nombre Bicicleta: " + v.getNombreBici());
                System.out.println("Stock: " + v.getStock());
                System.out.println("----------------------------");
            }

        } catch (Exception e) {
            System.out.println("❌ Error al consumir el servicio: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
