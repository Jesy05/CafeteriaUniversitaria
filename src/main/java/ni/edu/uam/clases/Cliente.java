package ni.edu.uam.clases;

import java.util.List;
import javax.swing.JOptionPane;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void hacerPedido(Cajero cajero, List<Producto> seleccion, Cocina cocina) {
        JOptionPane.showMessageDialog(null, "Cliente " + nombre + ", gracias por su pedido.");
        cajero.recibirPedido(seleccion, cocina, this);
    }

    public void recibirNotificacion() {
        JOptionPane.showMessageDialog(null, "Cliente " + nombre + ": ¡Muchas gracias por su servicio! Retiro mi pedido :D");
    }
}