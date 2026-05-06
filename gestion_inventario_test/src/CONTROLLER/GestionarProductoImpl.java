
package CONTROLLER;

import MODEL.Producto;
import java.util.ArrayList;

public class GestionarProductoImpl implements GestionarProducto{

    private ArrayList<Producto> lista = new ArrayList<Producto>();
    
    @Override
    public void registrar(Producto p) {
        lista.add(p);
    }

    @Override
    public void actualizar(Producto p) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void eliminar(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ArrayList<Producto> listar() {
        return lista;
        }

    @Override
    public ArrayList<Producto> buscarId() {
    return lista.;    
    }
    
}
