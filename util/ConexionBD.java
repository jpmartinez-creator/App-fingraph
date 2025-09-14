package util;

public class ConexionBD {
    private static ConexionBD instancia;

    private ConexionBD() {
        // Config real si usas BD; aquí simulamos
        System.out.println("🔗 Conexión BD inicializada (simulada)");
    }

    public static synchronized ConexionBD getInstancia() {
        if (instancia == null) instancia = new ConexionBD();
        return instancia;
    }
}
