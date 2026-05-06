package ni.edu.uam.clases;

import javax.swing.JOptionPane;

// simulacion de proceso
public class Cocina {
    public void prepararPedido(Pedido pedido, Cajero cajero) {
        pedido.cambiarEstado("en preparación");

        JOptionPane.showMessageDialog(null, "Cocinando los productos...");

        pedido.cambiarEstado("listo");
        cajero.notificarPedidoListo(pedido);
    }
}