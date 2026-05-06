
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
    
    public void eliminar(int id) {
        Producto encontrado = buscarId(id);
        if (encontrado != null) {
            lista.remove(encontrado);
        }
    }
    
    public void actualizar(int id, double nuevoPrecio, int nuevoStock) {
        Producto encontrado = buscarId(id);
        if (encontrado != null) {
            encontrado.setPrecio(nuevoPrecio);
            encontrado.setStock(nuevoStock);
        }
    }
}

