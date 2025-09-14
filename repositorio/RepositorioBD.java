package repositorio;

public class RepositorioBD {
    private static RepositorioBD instancia;

    private RepositorioBD() {
        System.out.println("[RepositorioBD] Instancia única creada (simulada).");
    }

    public static synchronized RepositorioBD getInstancia() {
        if (instancia == null) {
            instancia = new RepositorioBD();
        }
        return instancia;
    }

    // Métodos simulados de conexión o logs
    public void conectar() {
        System.out.println("[RepositorioBD] conectar()");
    }

    public void cerrar() {
        System.out.println("[RepositorioBD] cerrar()");
    }
}
