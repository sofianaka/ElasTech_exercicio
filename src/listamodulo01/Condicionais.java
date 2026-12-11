package listamodulo01;
import java.util.Scanner;
public class Condicionais {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        exercicio5();
        exercicio6();
        miniDesafio();
    }

    static void exercicio1() {
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }
    }

    static void exercicio2() {
        System.out.print("Número: ");
        int numero = sc.nextInt();
        if (numero % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
    }

    static void exercicio3() {
        System.out.print("Primeiro número: ");
        int numero1 = sc.nextInt();
        System.out.print("Segundo número: ");
        int numero2 = sc.nextInt();
        if (numero1 > numero2) {
            System.out.println("O maior é " + numero1);
        } else if (numero2 > numero1) {
            System.out.println("O maior é " + numero2);
        } else {
            System.out.println("Os números são iguais");
        }
    }

    static void exercicio4() {
        System.out.print("Nota: ");
        double nota = sc.nextDouble();
        if (nota >= 7) {
            System.out.println("Aprovada");
        } else if (nota >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovada");
        }
    }

    static void exercicio5() {
        System.out.print("Escolha um número de 1 a 3: ");
        int opcao = sc.nextInt();
        switch (opcao) {
            case 1:
                System.out.println("Chocolate");
                break;
            case 2:
                System.out.println("Morango");
                break;
            case 3:
                System.out.println("Açaí");
                break;
            default:
                System.out.println("Opção inválida");
        }
    }

    static void exercicio6() {
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        if (idade < 12 || idade >= 60) {
            System.out.println("Ingresso: R$ 10");
        } else {
            System.out.println("Ingresso: R$ 25");
        }
    }

    static void miniDesafio() {
        System.out.print("Lado 1: ");
        double lado1 = sc.nextDouble();
        System.out.print("Lado 2: ");
        double lado2 = sc.nextDouble();
        System.out.print("Lado 3: ");
        double lado3 = sc.nextDouble();

        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("Equilátero");
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("Isósceles");
        } else {
            System.out.println("Escaleno");
        }
    }
}
