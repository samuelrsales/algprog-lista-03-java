import java.util.Scanner;

public class Ex2CalculadoraTroco {
    public static void main(String[] args) {
        int nota50 = 0;
        int nota20 = 0;
        int nota10 = 0;
        int nota5 = 0;
        int nota2 = 0;
        int nota1 = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Valor pago: ");
        double valorPago = scanner.nextDouble();
        
        System.out.println("Valor da compra: ");
        double valorCompra = scanner.nextDouble();


        if (valorPago < valorCompra) {
            System.out.println("Quantia pago insuficiente!");
        } else {

            double troco = valorPago - valorCompra;

            do {
                if (troco >= 50) {
                    nota50 += 1;
                    troco -= 50;
                } else if (troco >= 20) {
                    nota20 += 1;
                    troco -= 20;
                } else if (troco >= 10) {
                    nota10 += 1;
                    troco -= 10;
                } else if (troco >= 5) {
                    nota5 += 1;
                    troco -= 5;
                } else if (troco >= 2) {
                    nota2 += 1;
                    troco -= 2;
                } else if (troco >= 1) {
                    nota1 += 1;
                    troco -= 1;
                }
            } while(troco > 0);

            System.out.println("Notas de R$50: " + nota50);
            System.out.println("Notas de R$20: " + nota20);
            System.out.println("Notas de R$10: " + nota10);
            System.out.println("Notas de R$5: " + nota5);
            System.out.println("Notas de R$2: " + nota2);
            System.out.println("Notas de R$1: " + nota1);
        }

        scanner.close();

    }
}
