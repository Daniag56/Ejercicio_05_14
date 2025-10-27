import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int potencia = 1;
            System.out.print("Introduzca una base para calcular dicha potencia: ");
            int base = sc.nextInt();
            System.out.print("Introduzca un exponente: ");
            int exponente = sc.nextInt();
            
            for (int i = 0; i < exponente; i++) {
                potencia *= base;
            }
            System.out.printf("La potencia del numero base es : %d",potencia );
        }
    }
}
