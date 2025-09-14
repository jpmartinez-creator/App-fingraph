package pago;

import Modelo.Usuario;

public interface Pago {
    void procesarPago(double monto, Usuario usuario);

}
