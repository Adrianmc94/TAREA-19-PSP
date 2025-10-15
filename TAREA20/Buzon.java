package TAREA20;

import javax.swing.*;

// clase Buzon donde se lee y se escribe
public class Buzon {

    private String mensaje = "";

    //metodo sincronizado que escribe en el buzon
    public synchronized void WriteMailBox() {

        // Esperar mientras el mensaje NO esté vacío (buzón lleno)
        while (!mensaje.isEmpty()) {
            try {
                System.out.println("Escritor esperando: El buzón está lleno.");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Si el buzon está vacio, escribimos el mensaje
        String input = JOptionPane.showInputDialog("Introduce el mensaje ");

        if (input == null || input.isEmpty()) {
            mensaje = "Mensaje por defecto (escrito al cancelar/dejar vacío)";
        } else {
            mensaje = input;
        }

        System.out.println("Mensaje añadido al buzón: \"" + mensaje + "\"");

        // notificamos al resto de hilos (lectores) que ya pueden hacer sus operaciones
        notifyAll();
    }

    public synchronized void ReadMailBox() {

        // Esperar mientras el buzón esté vacío, no se puede leer.
        while (mensaje.isEmpty()) {
            try {
                System.out.println("Lector esperando: El buzón está vacío.");
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Si no está vacío:
        System.out.println("El mensaje del buzón es: \"" + mensaje + "\"");

       // vaciamos el buzón despues de la lectura
        mensaje = "";
        System.out.println("Buzón vaciado después de la lectura.");

        // notificamos al resto de hilos (escritores) que ya pueden hacer sus operaciones
        notifyAll();
    }
}