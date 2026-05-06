package VIEW;

import CONTROLLER.InventarioService;
import MODEL.Producto;
import java.util.Scanner;

public class Menu {

    private InventarioService servicio = new InventarioService();
    private Scanner scanner = new Scanner(System.in);

    public void mostrar() {
        int opcion = 0;
        do {
            System.out.println("\n=== MENÚ INVENTARIO ===");
            System.out.println("1. Registrar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            switch (opcion) {
    case 1:
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        servicio.registrar(new Producto(id, nombre, precio, stock));
        System.out.println("Producto registrado!");
        break;

    case 2:
        for (Producto p : servicio.listar()) {
            System.out.println(p.getId() + " | " + p.getNombre() + " | " + p.getPrecio() + " | " + p.getStock());
        }
        break;

    case 3:
        System.out.print("ID a buscar: ");
        Producto encontrado = servicio.buscarId(scanner.nextInt());
        if (encontrado != null) {
            System.out.println(encontrado.getId() + " | " + encontrado.getNombre() + " | " + encontrado.getPrecio() + " | " + encontrado.getStock());
        } else {
            System.out.println("Producto no encontrado");
        }
        break;

    case 4:
        System.out.print("ID a actualizar: ");
        int actId = scanner.nextInt();
        System.out.print("Nuevo precio: ");
        double actPrecio = scanner.nextDouble();
        System.out.print("Nuevo stock: ");
        int actStock = scanner.nextInt();
        servicio.actualizar(actId, actPrecio, actStock);
        System.out.println("Producto actualizado!");
        break;

    case 5:
        System.out.print("ID a eliminar: ");
        servicio.eliminar(scanner.nextInt());
        System.out.println("Producto eliminado!");
        break;

    case 6:
        System.out.println("Hasta luego!");
        break;

    default:
        System.out.println("Opción inválida");
}
        } while (opcion != 6);
    }
}