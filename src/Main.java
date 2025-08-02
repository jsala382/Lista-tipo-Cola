import caja.Caja;
import pantallaSimulacion.PantallaSimulacion;

import javax.swing.*;
import javax.swing.event.SwingPropertyChangeSupport;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            new PantallaSimulacion().setVisible(true);
        });
    }
}