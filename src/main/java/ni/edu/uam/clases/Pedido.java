package ni.edu.uam.clases;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class Pedido {
    private List<Producto> productos;
    private String estado;

    public Pedido() {
        this.productos = new ArrayList<>();
        this.estado = "Pendiente";
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void cambiarEstado(String e) {
        this.estado = e;
        JOptionPane.showMessageDialog(null, "Actualización: El pedido está " + e);
    }

    public List<Producto> getProductos() {
        return productos;
    }
}