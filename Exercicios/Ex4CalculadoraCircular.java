import java.util.Scanner;

public class Ex4CalculadoraCircular {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o RAIO do seu circulo ou esfera: ");
        double raio = scanner.nextDouble();

        System.out.println("1: calcular e imprimir o perímetro do círculo.");
        System.out.println("2: calcular e imprimir a área do círculo");
        System.out.println("3: calcular e imprimir o volume da esfera.");
        System.out.println("\n DIGITE O VALOR DA OPERAÇÃO DESEJADA: ");
        int opcao = scanner.nextInt();

        if (opcao == 1) {
            double perimetroCirculo = (2 * Math.PI) * raio;
            System.out.println("O perímetro do círculo é: " + perimetroCirculo);
        } else if (opcao == 2) {
            double areaCirculo = Math.PI * Math.pow(raio, 2);
            System.out.println("O área do círculo é: " + areaCirculo);
        } else if (opcao == 3) {
            double volumeEsfera = (Math.PI * 4/3) * Math.pow(raio, 3);
            System.out.println("O voluma deste esfera é: " + volumeEsfera);
        } else {
            System.out.println("Digite uma opção válida");
        }

        scanner.close();
    }
}
