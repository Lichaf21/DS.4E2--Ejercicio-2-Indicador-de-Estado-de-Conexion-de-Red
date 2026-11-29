import java.util.ArrayList;
import java.util.List;

// 1. Interfaz del Observador
interface ObservadorRed {
    void actualizarEstadoRed(String nuevoEstado);
}

// 2. Interfaz del Sujeto
interface SujetoRed {
    void registrarObservador(ObservadorRed o);
    void desvincularObservador(ObservadorRed o);
    void notificarObservadores();
}

// 3. Sujeto Concreto
class MonitorRed implements SujetoRed {
    private List<ObservadorRed> observadores;
    private String estadoConexion;

    public MonitorRed() {
        this.observadores = new ArrayList<>();
        this.estadoConexion = "Desconectado";
    }

    public String getEstadoConexion() {
        return estadoConexion;
    }

    @Override
    public void registrarObservador(ObservadorRed o) {
        observadores.add(o);
        System.out.println("[SISTEMA] Componente visual registrado en monitor de red.");
    }

    @Override
    public void desvincularObservador(ObservadorRed o) {
        observadores.remove(o);
        System.out.println("[SISTEMA] Componente visual desvinculado del monitor de red.");
    }

    @Override
    public void notificarObservadores() {
        for (ObservadorRed o : observadores) {
            o.actualizarEstadoRed(estadoConexion);
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        this.estadoConexion = nuevoEstado;
        System.out.println("\n[MONITOR RED] Cambio en estado de red detectado: " + nuevoEstado);
        notificarObservadores();
    }
}

// 4. Observadores Concretos
class IconoBarraHerramientas implements ObservadorRed {
    @Override
    public void actualizarEstadoRed(String nuevoEstado) {
        String icono;
        if ("Conectado".equalsIgnoreCase(nuevoEstado)) {
            icono = "[VERDE - SENAL OPTIMA]";
        } else if ("Intermitente".equalsIgnoreCase(nuevoEstado)) {
            icono = "[AMARILLO - SENAL INESTABLE]";
        } else {
            icono = "[ROJO - SIN SENAL]";
        }
        System.out.println("[ICONO BARRA HERRAMIENTAS] Cambio visual -> " + icono);
    }
}

class TextoBarraEstado implements ObservadorRed {
    @Override
    public void actualizarEstadoRed(String nuevoEstado) {
        System.out.println("[TEXTO BARRA ESTADO] Etiqueta actualizada: Estado actual de red -> " + nuevoEstado);
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   INDICADOR DE ESTADO DE RED - OBSERVER         ");
        System.out.println("==================================================\n");

        MonitorRed monitor = new MonitorRed();

        ObservadorRed icono = new IconoBarraHerramientas();
        ObservadorRed texto = new TextoBarraEstado();

        System.out.println("--- Suscribiendo componentes visuales ---");
        monitor.registrarObservador(icono);
        monitor.registrarObservador(texto);

        // Cambio 1: Conectado
        monitor.cambiarEstado("Conectado");

        // Cambio 2: Intermitente
        monitor.cambiarEstado("Intermitente");

        // Cambio 3: Desconectado
        monitor.cambiarEstado("Desconectado");
    }
}