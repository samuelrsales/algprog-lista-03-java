import java.util.Scanner;

public class Ex3Equacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o coeficiente 'a': ");
        double a = scanner.nextDouble(); 
        
        System.out.println("Informe o coeficiente 'b': ");
        double b = scanner.nextDouble(); 

        System.out.println("Informe o coeficiente 'c': ");
        double c = scanner.nextDouble(); 

        System.out.println("Informe o discriminante (delta): ");
        double discriminante = scanner.nextDouble(); 
        
        if (a == 0 && b == 0 && c != 0) {
            System.out.println("Coeficientes informados incorretamente.");
        } else if (a == 0 && b != 0) {
            System.out.println("Essa é uma equação de primeiro grau");
        } else if (discriminante < 0) {
            System.out.println("Esta equação não possui raízes reais");
        } else if (discriminante == 0) {
            System.out.println("Esta equação possui duas raízes reais iguais");
        } else if (discriminante > 0) {
            System.out.println("Esta equação possui duas raízes reais diferentes");
        } 

        scanner.close();
    }
}
