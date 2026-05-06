
package CONTROLLER;

import MODEL.Producto;
import java.util.ArrayList;


public interface GestionarProducto {
    
    void registrar(Producto p);
    void actualizar(Producto p);
    void eliminar(int id);
    ArrayList<Producto> listar();
    ArrayList<Producto> buscarId();
}
