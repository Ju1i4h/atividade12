package _01estruturaSequencial;

import java.util.Scanner;

public class exercicio_06 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("--- Informações da Peça 1 ---");
        System.out.print("Código da Peça 1: ");
        int codigo1 = sc.nextInt();
        System.out.print("Número de Peças 1: ");
        int numeroPecas1 = sc.nextInt();
        System.out.print("Valor Unitário da Peça 1: ");
        double valorUnitario1 = sc.nextDouble();
        System.out.println("\n--- Informações da Peça 2 ---");
        System.out.print("Código da Peça 2: ");
        int codigo2 = sc.nextInt();
        System.out.print("Número de Peças 2: ");
        int numeroPecas2 = sc.nextInt();
        System.out.print("Valor Unitário da Peça 2: ");
        double valorUnitario2 = sc.nextDouble();
        double totalPagar = (numeroPecas1 * valorUnitario1) + (numeroPecas2 * valorUnitario2);
        System.out.println("\nValor a ser pago: R$ " +(totalPagar));
    }
}
