package co.edu.uniquindio.poo;

public class App {
    public static void main(String[] args) {
        
       sumar(5, 0);

    }

    public static void sumar(int indice, int suma){
        if (indice == 0){
            System.out.println(suma);
            return;
        }
        sumar(indice-1, suma+ indice);
    }
}
