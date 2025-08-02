package cliente;

public class Cliente {
    private int minutoLlegada;
    private int tiempoAtencion;
    private int minutoInicioAtencion;

    public Cliente(int minutoLlegada) {
        this.minutoLlegada = minutoLlegada;
        this.minutoInicioAtencion= -1;
    }

    public int getMinutoInicioAtencion() {
        return minutoInicioAtencion;
    }

    public int getTiempoAtencion() {
        return tiempoAtencion;
    }

    public int getMinutoLlegada() {
        return minutoLlegada;
    }

    public void setTiempoAtencion(int tiempoAtencion) {
        this.tiempoAtencion = tiempoAtencion;
    }

    public void setMinutoInicioAtencion(int minutoInicioAtencion) {
        this.minutoInicioAtencion = minutoInicioAtencion;
    }

    public boolean estaAtendido(int minutoActual){
        return minutoInicioAtencion != -1 && (minutoInicioAtencion+tiempoAtencion) <= minutoActual;
    }
}
