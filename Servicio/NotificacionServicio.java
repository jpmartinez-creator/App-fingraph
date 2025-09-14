
package Servicio;

import Observador.Observador;
import Observador.Sujeto;
import Modelo.Notificacion;

import java.util.ArrayList;
import java.util.List;

public class NotificacionServicio implements Sujeto {
    private final List<Observador> observadores = new ArrayList<>();
    private final List<Notificacion> historial = new ArrayList<>();

    public void enviar(Notificacion n) {
        historial.add(n);
        notificarObservadores("Notificación: " + n.getMensaje());
    }

    public List<Notificacion> obtenerHistorial() {
        return new ArrayList<>(historial);
    }

    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void eliminarObservador(Observador o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores(String mensaje) {
        for (Observador o : observadores)
            o.actualizar(mensaje);
    }
}
