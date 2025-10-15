package TAREA19;

public class ContadorVocalesEstructurado {

    static class Totalizador {
        // Variable estática y compartida
        public static int totalVocales = 0;

        // Método con synchronized
        public static synchronized void sumar(int cantidad) {

            totalVocales += cantidad;
        }

        public static int getTotal() {
            return totalVocales;
        }
    }

    static class HiloContador extends Thread {
        private final char vocal;
        private final String texto;

        // El constructor asigna la vocal que este hilo debe contar
        public HiloContador(char vocal, String texto) {
            this.vocal = vocal;
            // Almacenamos el texto en minúsculas para simplificar el conteo
            this.texto = texto.toLowerCase();
        }

        @Override
        public void run() {
            int conteoLocal = 0;

            for (int i = 0; i < texto.length(); i++) {
                if (texto.charAt(i) == this.vocal) {
                    conteoLocal++;
                }
            }

            Totalizador.sumar(conteoLocal);
        }
    }

    public static void main(String[] args) {
        final String TEXTO =
                "Odio esto de los hilos";

        System.out.println("--- INICIO: Conteo Concurrente de Vocales ---");

        char[] vocales = {'a', 'e', 'i', 'o', 'u'}; // aqui se define que hay 5 tareas = 5 hilos
        Thread[] hilos = new Thread[vocales.length];// El array de hilos tendrá tamaño 5

        // 1. Creación y lanzamiento de los 5 hilos
        for (int i = 0; i < vocales.length; i++) { // el bucle se ejecuta 5 veces

            // Asignamos una vocal diferente a cada hilo
            hilos[i] = new HiloContador(vocales[i], TEXTO);
            hilos[i].start();
        }

        // 2. Esperar a que todos los hilos terminen (join())
        try {
            for (Thread hilo : hilos) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Error: Simulación interrumpida.");
        }

        // 3. Mostrar el saldo final
        System.out.println("----------------------------------------------");
        System.out.println("Texto analizado: " + TEXTO.length() + " caracteres.");
        System.out.println("Total de Vocales Contadas: " + Totalizador.getTotal());
        System.out.println("----------------------------------------------");
    }
}
