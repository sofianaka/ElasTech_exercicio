package listamodulo01;
import java.util.Scanner;

public class Loops {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        exercicio5();
        exercicio6();
        exercicio7();
        miniDesafio();
    }

    static void exercicio1() {
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }
    }

    static void exercicio2() {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Fim!");
    }

    static void exercicio3() {
        System.out.print("Número para a tabuada: ");
        int numero = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }

    static void exercicio4() {
        for (int i = 2; i <= 30; i += 2) {
            System.out.println(i);
        }
    }

    static void exercicio5() {
        int soma = 0;
        for (int i = 1; i <= 100; i++) {
            soma += i;
        }
        System.out.println("Soma de 1 a 100: " + soma);
    }

    static void exercicio6() {
        int contador = 1;
        while (contador <= 20) {
            System.out.println(contador);
            contador++;
        }
    }

    static void exercicio7() {
        int energia = 3;
        do {
            System.out.println("Jogando...");
            energia--;
        } while (energia > 0);
    }

    static void miniDesafio() {
        System.out.print("Digite a altura: ");
        int altura = sc.nextInt();
        for (int linha = 1; linha <= altura; linha++) {
            for (int coluna = 1; coluna <= linha; coluna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
