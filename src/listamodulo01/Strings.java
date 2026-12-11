package listamodulo01;
import java.util.Scanner;
public class Strings {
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
        System.out.print("Nome completo: ");
        String nomeCompleto = sc.nextLine();
        System.out.println("Quantidade de caracteres: " + nomeCompleto.length());
    }

    static void exercicio2() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.println(nome.toUpperCase());
        System.out.println(nome.toLowerCase());
    }

    static void exercicio3() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.println("Primeira letra: " + nome.charAt(0));
    }

    static void exercicio4() {
        System.out.print("Frase: ");
        String frase = sc.nextLine();
        System.out.print("Palavra: ");
        String palavra = sc.nextLine();
        if (frase.contains(palavra)) {
            System.out.println("A palavra aparece na frase.");
        } else {
            System.out.println("A palavra não aparece na frase.");
        }
    }

    static void exercicio5() {
        System.out.print("Nome: ");
        String nome1 = sc.nextLine();
        System.out.print("Nome de novo: ");
        String nome2 = sc.nextLine();
        if (nome1.equalsIgnoreCase(nome2)) {
            System.out.println("Os nomes são iguais.");
        } else {
            System.out.println("Os nomes são diferentes.");
        }
    }

    static void exercicio6() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.println(nome.trim().toUpperCase());
    }

    static void miniDesafio() {
        System.out.print("Palavra: ");
        String palavra = sc.nextLine().trim().toLowerCase();
        char primeira = palavra.charAt(0);
        char ultima = palavra.charAt(palavra.length() - 1);
        if (primeira == ultima) {
            System.out.println("Sim, começa e termina com a mesma letra.");
        } else {
            System.out.println("Não, começa e termina com letras diferentes.");
        }
    }
}
