package TAREA20;

/**
 * Clase main donde ejecutamos el programa
 * @Author Adrian
 * @version 1.0
 */

public class Main {
    //variable compartida del numero de lectores y escritores del buzon
    private static final int numeroLectoresEscritores = 10;

    public static void main(String[] args) {

        //hacemos el objeto de tipo buzon que será el miso para Lectura y Escritura
        Buzon buzon = new Buzon();

        //llamamos a dos los hilos pasádole por parámetro el buzon y el número
        Thread hiloLector = new Thread(new Lector(buzon, numeroLectoresEscritores));
        Thread hiloEscritura = new Thread(new Escritor(buzon,numeroLectoresEscritores));

        //iniciamos los hilos
        hiloLector.start();
        hiloEscritura.start();

    }
}
