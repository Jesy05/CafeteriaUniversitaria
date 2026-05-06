package ni.edu.uam.main;

import ni.edu.uam.clases.*;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String nombreCliente = JOptionPane.showInputDialog("(✿◌ˊᵕˋ)-*♡‧₊˚Bienvenido a la Cafetería.<3 \n¿Cuál es su nombre?");
        if (nombreCliente == null || nombreCliente.isEmpty()) nombreCliente = "Invitado";

        Cliente cliente = new Cliente(nombreCliente);
        Cajero cajero = new Cajero("Walter");
        Cocina cocina = new Cocina();
        List<Producto> carrito = new ArrayList<>();

        boolean agregarMas = true;
        while (agregarMas) {
            String prodNombre = JOptionPane.showInputDialog("Ingrese el nombre del producto \nque quiere ordenar (ej: Café, Muffin):");
            if (prodNombre != null && !prodNombre.isEmpty()) {
                carrito.add(new Producto(prodNombre, 0.0));
            }

            int respuesta = JOptionPane.showConfirmDialog(null, "¿Desea agregar otro producto?",
                    "Menú", JOptionPane.YES_NO_OPTION);
            agregarMas = (respuesta == JOptionPane.YES_OPTION);
        }

        if (!carrito.isEmpty()) {
            cliente.hacerPedido(cajero, carrito, cocina);
        } else {
            JOptionPane.showMessageDialog(null, "No se seleccionaron productos. Saliendo...");
        }
    }
}