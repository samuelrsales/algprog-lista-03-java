import java.util.Scanner;

public class Ex5Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Infome o primeiro número: ");
        double num1 = sc.nextDouble();
        System.out.println("Infome o segundo número: ");
        double num2 = sc.nextDouble();
        
        System.out.println("Infome o operador: ");
        char operador = sc.next().charAt(0);

        switch (operador) {
            case '+':
                System.out.println("Resultado: " + (num1 + num2));
                break;
            case '-':
                System.out.println("Resultado: " + (num1 - num2));
                break;
            case '*':
                System.out.println("Resultado: " + (num1 * num2));
                break;

            case '/':
            case '^':
                System.out.println("Resultado: " + (num1 / num2));
                break;
                
            default:
                System.out.println("Digite um operado válido.");
                break;
        }
        

        sc.close();
    }
}
