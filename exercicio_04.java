package _01estruturaSequencial;

import java.util.Scanner;

public class exercicio_04 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Digite o número do funcionário:");
        int numeroFuncionario = sc.nextInt();
        System.out.println("Digite o número de horas trabalhadas:");
        int horasTrabalhadas = sc.nextInt();
        System.out.println("Digite o valor que recebe por hora:");
        double valorHora = sc.nextDouble();
        double salario = horasTrabalhadas * valorHora;
        System.out.printf("NUMBER = %d%n", numeroFuncionario);
        System.out.printf("SALARY = U$ %.2f%n", salario);
    }
}
