package Servicio;


import Modelo.Gasto;
import Modelo.Ingreso;

import java.util.ArrayList;
import java.util.List;

public class ServicioContabilidad {

    private List<Ingreso> ingresos;
    private List<Gasto> gastos;

    public ServicioContabilidad() {
        this.ingresos = new ArrayList<>();
        this.gastos = new ArrayList<>();
    }

    // --- Métodos para ingresos ---
    public void registrarIngreso(Ingreso ingreso) {
        ingresos.add(ingreso);
    }

    public List<Ingreso> obtenerIngresos() {
        return ingresos;
    }

    // --- Métodos para gastos ---
    public void registrarGasto(Gasto gasto) {
        gastos.add(gasto);
    }

    public List<Gasto> obtenerGastos() {
        return gastos;
    }

    // --- Balance general ---
    public double calcularBalance() {
        double totalIngresos = ingresos.stream().mapToDouble(Ingreso::getMonto).sum();
        double totalGastos = gastos.stream().mapToDouble(Gasto::getMonto).sum();
        return totalIngresos - totalGastos;
    }
}
