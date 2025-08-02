package caja;

import cliente.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Caja {

    private int minutosTranscurridos = 479;
    private int clienteAtendidoCaja1 = 0;
    private int clienteAtendidoCaja2 = 0;
    private int clienteAtendidoCaja3 = 0;
    private int clienteQueSeFue = 0;
    private int tiempoEnLaCola = 0;


    List<Cliente> colaCliente1 = new ArrayList<>();
    List<Cliente> colaCliente2 = new ArrayList<>();
    List<Cliente> colaCliente3 = new ArrayList<>();

    Random random = new Random();
    int minutosHastaProximaLLegada = random.nextInt(2) + 2;

    public void reccorrerMinutosCliente() {
        for (int i = 0; i <= minutosTranscurridos; i++) {
            atenderClientes(colaCliente1, 1, i);
            atenderClientes(colaCliente2, 2, i);
            atenderClientes(colaCliente3, 3, i);
            if (minutosHastaProximaLLegada == 0) {
                Cliente nuevoCliente = new Cliente(i);
                if (colaCliente1.size() <= colaCliente2.size() && colaCliente1.size() <= colaCliente3.size() && colaCliente1.size() < 6) {
                    colaCliente1.add(nuevoCliente);
                    System.out.println("Ha llegado un nuevo cliente en " + i + " minutos");
                } else if (colaCliente2.size() <= colaCliente1.size() && colaCliente2.size() <= colaCliente3.size() && colaCliente2.size() < 6) {
                    colaCliente2.add(nuevoCliente);
                    System.out.println("Ha llegado un nuevo cliente en " + i + " minutos");
                } else if (colaCliente3.size() <= colaCliente1.size() && colaCliente3.size() <= colaCliente2.size() && colaCliente3.size() < 6) {
                    colaCliente3.add(nuevoCliente);
                    System.out.println("Ha llegado un nuevo cliente en " + i + " minutos" );
                } else {
                    clienteQueSeFue++;
                    System.out.println("Todas las colas estan llenas");
                }
                minutosHastaProximaLLegada = random.nextInt(2) + 2;
            } else {
                minutosHastaProximaLLegada--;
            }
        }
    }

    public void atenderClientes(List<Cliente> cola, int numCaja, int minActual) {
        if (!cola.isEmpty()) {
            Cliente cliente = cola.get(0);
            if (cliente.getMinutoInicioAtencion() == -1) {
                cliente.setMinutoInicioAtencion(minActual);
                cliente.setTiempoAtencion(random.nextInt(5) + 7);
                System.out.println("El cliente empezo hacer cola en la caja:  " + numCaja + " en el minuto  " + minActual);
            }
            if (cliente.estaAtendido(minActual)) {
                cola.remove(0);
                int tiempoEnEspera = cliente.getMinutoInicioAtencion() - cliente.getMinutoLlegada();
                tiempoEnLaCola = tiempoEnLaCola + tiempoEnEspera;
                System.out.println("El cliente atendido en la caja :  " + numCaja + " y se demoro " + tiempoEnEspera + "minuts");
                if(numCaja == 1){
                    clienteAtendidoCaja1++;
                } else if (numCaja == 2) {
                    clienteAtendidoCaja2++;
                }else {
                    clienteAtendidoCaja3++;
                }
            }
        }
    }

    public void mostrarEstadisticas(){
        System.out.println("Cliente atendido en caja 1: " + clienteAtendidoCaja1);
        System.out.println("Cliente atendido en cajas 2: " + clienteAtendidoCaja2);
        System.out.println("Cliente atendido en caja 3: "+ clienteAtendidoCaja3);
        System.out.println("Clientes que no fueron atendidos son: "+ clienteQueSeFue);
        int totalAtendidos = clienteAtendidoCaja1 + clienteAtendidoCaja2 +clienteAtendidoCaja3;
        if(totalAtendidos > 0){
            double promedioEspera = (double) tiempoEnLaCola / totalAtendidos;
            System.out.println("Tiempo promedio en cola " +String.format("%.2f", promedioEspera) + " minutos ");
        }
    }

}
