package TAREA20;

public class Lector implements Runnable {

    //variables privadas de tipo buzon y lectores
    private Buzon buzon;
    private int numeroLectores;

    //Constructor de la clase


    public Lector(Buzon buzon, int numeroLectores) {
        this.buzon = buzon;
        this.numeroLectores = numeroLectores;
    }
    //metodo de ejecución del hilo
    @Override
    public void run(){
        for (int i = 0; i < numeroLectores;i++){ // bucle para que de tantas vueltas como numero de lectores haya
            buzon.ReadMailBox();
        }
    }

}
