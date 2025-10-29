package SRC.Model;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Administrador {
    ArrayList<ProductoBase>Listaproductos;

    public Administrador() {
        Listaproductos = new ArrayList<>();
    }
    public String Showinfo(){
        String info="";
        for (ProductoBase productoBase : Listaproductos) {
            info+="Nombre:"+productoBase.getNombre()+"|Cantidad"+productoBase.getCantidad()+"|fechaingreso:"+productoBase.getFechaIngreso()+"|Precio:"+productoBase.getPrecio();
        }
        return info;
    }
    public ProductoBase encontrarProducto(String nombreProducto){
        for (ProductoBase productoBase : Listaproductos) {
            if (productoBase.getNombre().equals(nombreProducto)) {
                return productoBase;
            }
        }
        return null;
    }
    
}
