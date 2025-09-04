package concurrentehilos; 
// Declara el paquete donde vive esta clase.

import java.util.Random; 
// Importa la clase Random para generar esperas (sleep) aleatorias.

public class ConcurrenteHilos { 
// Declara la clase pública.

    public static void main(String[] args) { 

        Runnable ejecutar = () -> { 
        // Crea un Runnable usando una expresión lambda.
        // Es el "cuerpo" que ejecutará cada hilo.

            System.out.println("Comienza " + Thread.currentThread().getName());
            // Imprime un mensaje con el nombre del hilo que está corriendo este Runnable.

            try {
                Thread.sleep((long) (new Random().nextDouble() * 1000));
                // Pausa el hilo actual entre 0 y 1000 milisegundos.
                // new Random().nextDouble() da un valor en [0.0, 1.0),
                // se multiplica por 1000 y se castea a long para pasarlo a sleep.
            } catch (InterruptedException e) {
                e.printStackTrace();
                // Si el hilo es interrumpido mientras "duerme", se captura la excepción
                // y se imprime el stack trace. (Buena práctica: también podrías restaurar
                // el estado de interrupción con Thread.currentThread().interrupt()).
            }

            System.out.println("Termina " + Thread.currentThread().getName());
            // Mensaje cuando el hilo termina su trabajo.
        };
        // Fin de la definición del Runnable.

        Thread hilo1 = new Thread(ejecutar, "Hilo 1");
        Thread hilo2 = new Thread(ejecutar, "Hilo 2");
        Thread hilo3 = new Thread(ejecutar, "Hilo 3");
        Thread hilo4 = new Thread(ejecutar, "Hilo 4");
        Thread hilo5 = new Thread(ejecutar, "Hilo 5");
        // Crea 5 hilos, todos ejecutarán el mismo Runnable, pero con nombres distintos.

        System.out.println();
        // Imprime una línea en blanco (solo estética en la salida).

        hilo1.start();
        hilo2.start();
        hilo3.start();
        hilo4.start();
        hilo5.start();
        // Inicia cada hilo. A partir de aquí, corren en paralelo (concurrencia).
        // El orden real de los "Comienza"/"Termina" dependerá del planificador del SO.

        System.out.println();
        System.out.println("El hilo principal no espera por el resto de hilos");
        // El main (hilo principal) continúa sin llamar a join() sobre los hilos.
        // Nota: aunque el main termine, la JVM NO se cierra mientras haya hilos no-demonio
        // en ejecución (que es el caso aquí). Por eso verás todos los mensajes de los hilos.
    }
}

