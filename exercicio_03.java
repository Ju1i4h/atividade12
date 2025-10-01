package _01estruturaSequencial;

import java.sql.SQLOutput;
import java.util.Scanner;

public class exercicio_03 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("adicone o primeriro numero:");
      int A= sc.nextInt();
      System.out.println("ADiciona o 2 numero");
      int B = sc.nextInt();
      System.out.printf("Digite o 3 numero");
      int C = sc.nextInt();
      System.out.println("Digite o 4 numero");
      int D = sc.nextInt();

      int diferenca = 0;
      diferenca = (A*B-C*D);

        System.out.println("A diferença é: " +diferenca);


    }
}
