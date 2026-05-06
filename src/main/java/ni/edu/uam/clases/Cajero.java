package ni.edu.uam.clases;

import java.util.List;
import javax.swing.JOptionPane;

public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public void recibirPedido(List<Producto> items, Cocina cocina, Cliente cliente) {
        JOptionPane.showMessageDialog(null, "El cajero " + nombre + " está registrando su pedido...");
        Pedido nuevoPedido = new Pedido();

        for (Producto p : items) {
            nuevoPedido.agregarProducto(p);
        }

        enviarACocina(nuevoPedido, cocina, cliente);
    }

    public void enviarACocina(Pedido pedido, Cocina cocina, Cliente cliente) {
        JOptionPane.showMessageDialog(null, "Pedido enviado a cocina.");
        cocina.prepararPedido(pedido, this);
        notificarCliente(cliente);
    }

    public void notificarPedidoListo(Pedido pedido) {
        StringBuilder productosStr = new StringBuilder();
        List<Producto> productos = pedido.getProductos();
        
        for (int i = 0; i < productos.size(); i++) {
            productosStr.append(productos.get(i).getNombre());
            if (i < productos.size() - 2) {
                productosStr.append(", ");
            } else if (i == productos.size() - 2) {
                productosStr.append(" y ");
            }
        }
        
        JOptionPane.showMessageDialog(null, "Cajero " + nombre + ": Aquí tienes tu " + productosStr.toString() + ", gracias por tu compra :)");
    }

    public void notificarCliente(Cliente cliente) {
        cliente.recibirNotificacion();
    }
}