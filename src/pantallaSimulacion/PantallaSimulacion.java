package pantallaSimulacion;

import caja.Caja;

import javax.swing.*;
import java.awt.*;
import java.io.OutputStream;
import java.io.PrintStream;

public class PantallaSimulacion extends JFrame {
    private JTextArea areaTexto;
    private JButton btonSimulacion;
    private Caja caja;

    public PantallaSimulacion()  {
        setTitle("Simulacion de Atencion al Cliente");
        setSize(600,500);
        setLocationRelativeTo(null);
        setLayout(null);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane panelScroll = new JScrollPane(areaTexto);
        panelScroll.setBounds(20,20,550,350);
        add(panelScroll);

        btonSimulacion = new JButton("Activar simulacion");
        btonSimulacion.setBounds(200, 390, 180, 40);
        add(btonSimulacion);

        caja = new Caja();

        PrintStream printStream = new PrintStream(new OutputStream(){
            public void write(int b){
                areaTexto.append(String.valueOf((char)b));
                areaTexto.setCaretPosition(areaTexto.getDocument().getLength());
            }
        });
        System.setOut(printStream);
        System.setErr(printStream);

        btonSimulacion.addActionListener(e ->{
            btonSimulacion.setEnabled(false);
            new Thread(() ->{
                caja.reccorrerMinutosCliente();
                caja.mostrarEstadisticas();
                btonSimulacion.setEnabled(true);
            }).start();
        });

    }


}
