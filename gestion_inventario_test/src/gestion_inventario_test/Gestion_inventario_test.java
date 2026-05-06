
package gestion_inventario_test;

import CONTROLLER.InventarioService;
import MODEL.Producto;


public class Gestion_inventario_test {

    
    public static void main(String[] args) {
       
        InventarioService servicio = new InventarioService();

        Producto p1 = new Producto(1, "Manzana", 2500, 10);
        Producto p2 = new Producto(2, "Pera", 1800, 5);

        // Los registramos
        servicio.registrar(p1);
        servicio.registrar(p2);

        // Los listamos
        for (Producto p : servicio.listar()) {
            System.out.println(p.getId() + " - " + p.getNombre());
        }
    }
}
