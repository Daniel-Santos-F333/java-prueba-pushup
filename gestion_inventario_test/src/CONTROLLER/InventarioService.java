
package CONTROLLER;

import MODEL.Producto;
import java.util.ArrayList;
import java.util.Scanner;


public class InventarioService {
    
    private ArrayList<Producto> lista = new ArrayList<Producto>();
    
    public void registrar(Producto p) { 
        lista.add(p);
    }
    
    public ArrayList<Producto> listar() {
        return lista;
    }
    
    public Producto buscarId(int id) {
    for (Producto p : lista) {
        if (p.getId() == id) {
            return p;
        }
    }
    return null;
    }
}

