import java.util.Random;
import java.util.Scanner;

public class Ex6Sorteio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random sorteador = new Random();
        
        int numeroMenor;
        int numeroMaior;
        
        System.out.println("Informe um número: ");
        int num1 = sc.nextInt();
        
        System.out.println("Informe outro número: ");
        int num2 = sc.nextInt();

        if (num1 < num2){
            numeroMenor = num1;
            numeroMaior = num2;

            int numeroSorteado = sorteador.nextInt(numeroMaior - numeroMenor + 1) + numeroMenor;
            System.out.println("Número sorteado: " + numeroSorteado);
            
            if (numeroSorteado % 2 != 0) {
                System.out.println("Número sorteado é IMPAR");
            } else {
                System.out.println("Número sorteado é PAR");
            }
            
        } else if (num2 < num1) {
            numeroMenor = num2;
            numeroMaior = num1;
            
            int numeroSorteado = sorteador.nextInt(numeroMaior - numeroMenor + 1) + numeroMenor;
            System.out.println("Número sorteado: " + numeroSorteado);

            if (numeroSorteado % 2 != 0) {
                System.out.println("Número sorteado é IMPAR");
            } else {
                System.out.println("Número sorteado é PAR");
            }
            
        } else {
            System.out.println("Não digite número iguais.");
        }
        



        sc.close();
    }
}
