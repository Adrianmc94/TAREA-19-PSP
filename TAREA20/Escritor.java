package TAREA20;

public class Escritor implements  Runnable{
    //variables de buzon y numero de escritores
    private Buzon buzon;
    private int numeroEscritores;

    //constructor de la clase

    public Escritor(Buzon buzon, int numeroEscritores) {
        this.buzon = buzon;
        this.numeroEscritores = numeroEscritores;
    }

    // metodo que ejecuta el hilo
    @Override
    public void run(){
        for (int i = 0; i < numeroEscritores; i ++){
            buzon.WriteMailBox();
        }
    }
}
