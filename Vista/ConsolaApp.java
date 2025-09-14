package Vista;

import Controlador.ControladorTablero;
import Modelo.*;
import Servicio.*;

import repositorio.*;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ConsolaApp {
    private static ByteArrayOutputStream baos;
    private static PrintStream originalOut;

    public static void main(String[] args) {
        ejecutarDemos();
    }

    public static String ejecutarDemos() {
        // Capturar la salida de consola
        baos = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(baos));

        Scanner sc = new Scanner(System.in);

        // Crear componentes compartidos
        TransaccionRepositorio transRepo = new TransaccionRepositorio();
        UsuarioRepositorio userRepo = new UsuarioRepositorio();
        TransaccionServicio transService = new TransaccionServicio(transRepo);
        ControladorTablero controladorTablero = new ControladorTablero(transService);
        NotificacionServicio notificacionService = new NotificacionServicio();

        // Crear PagoServicio con parámetros correctos
        PagoServicio pagoService = new PagoServicio(0, LocalDateTime.now(), 0.0, "", "", "", "");

        UsuarioServicio usuarioServicio = new UsuarioServicio(userRepo);

        boolean running = true;
        while (running) {
            System.out.println("\n===== DEMO PATRONES (Consola) =====");
            System.out.println("1) Observer");
            System.out.println("2) Factory");
            System.out.println("3) Singleton");
            System.out.println("4) Strategy");
            System.out.println("5) Repository");
            System.out.println("6) Notificación");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1":
                    demoObserver(transService);
                    break;
                case "2":
                    demoFactory();
                    break;
                case "3":
                    demoSingleton();
                    break;
                case "4":
                    demoStrategy(pagoService);
                    break;
                case "5":
                    demoRepository(transRepo);
                    break;
                case "6":
                    demoNotificacion(notificacionService);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
        System.out.println("Fin del demo consola.");

        // Restaurar salida original y devolver resultado
        System.setOut(originalOut);
        return baos.toString();
    }

    // === DEMOS ===
    private static void demoObserver(TransaccionServicio transService) {
        System.out.println("\n--- OBSERVER ---");
        Transaccion t1 = new Ingreso(1, LocalDateTime.now(), 1200.0, "Salario", "Salario mensual", "EmpresaX");
        Transaccion t2 = new Gasto(2, LocalDateTime.now(), 45.5, "Comida", "Almuerzo", "Tarjeta");
        transService.registrarTransaccion(t1);
        transService.registrarTransaccion(t2);
    }

    private static void demoFactory() {
        System.out.println("\n--- FACTORY ---");
        pago.Pago p = pago.FabricaPago.crearPago("mercadopago", "user@mail.com");
    
        // Crear usuario simulado
        Modelo.Usuario usuario = new Modelo.Usuario(1, "Demo", "user@mail.com", "1234");
    
        // Llamar con monto y usuario
        p.procesarPago(25.0, usuario);
    }
    

    private static void demoSingleton() {
        System.out.println("\n--- SINGLETON ---");
        RepositorioBD a = RepositorioBD.getInstancia();
        RepositorioBD b = RepositorioBD.getInstancia();
        System.out.println("Instancias iguales? " + (a == b));
    }

    private static void demoStrategy(PagoServicio pagoService) {
        System.out.println("\n--- STRATEGY ---");
    
        // Usar solo la estrategia de MercadoPago
        pagoService.pagarConMercadoPago();
    
        System.out.println("✓ Pago procesado con MercadoPago como estrategia");
    }
    

    private static void demoRepository(TransaccionRepositorio repo) {
        System.out.println("\n--- REPOSITORY ---");
        Transaccion t = new Ingreso(99, LocalDateTime.now(), 300.0, "Freelance", "Proyecto X", "ClienteZ");
        repo.guardar(t);
        repo.buscarPorId(99).ifPresent(System.out::println);
        repo.eliminar(99);
    }

    private static void demoNotificacion(NotificacionServicio notService) {
        System.out.println("\n--- NOTIFICACIÓN ---");
        Modelo.Notificacion n1 = new Modelo.Notificacion(1, "Tu meta se actualizó");
        notService.enviar(n1);
        System.out.println("Historial: " + notService.obtenerHistorial().size());
    }
}