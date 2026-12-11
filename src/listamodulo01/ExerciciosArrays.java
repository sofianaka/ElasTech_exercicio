package listamodulo01;
import java.util.Scanner;
public class ExerciciosArrays {
    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        exercicio5();
        miniDesafio();
    }

    static void exercicio1() {
        String[] nomes = {"Ana", "Bia", "Carla", "Duda", "Eva"};
        System.out.println("Primeiro: " + nomes[0]);
        System.out.println("Terceiro: " + nomes[2]);
        System.out.println("Último: " + nomes[nomes.length - 1]);
    }

    static void exercicio2() {
        int[] notas = {8, 6, 10, 7, 9};
        for (int i = 0; i < notas.length; i++) {
            System.out.println(i + ": " + notas[i]);
        }
    }

    static void exercicio3() {
        int[] notas = {8, 6, 10, 7, 9};
        int soma = 0;
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        double media = (double) soma / notas.length;
        System.out.println("Soma: " + soma);
        System.out.printf("Média: %.2f%n", media);
    }

    static void exercicio4() {
        int[] numeros = {12, 45, 7, 33, 21};
        int maior = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }
        System.out.println("Maior número: " + maior);
    }

    static void exercicio5() {
        int[] notas = {8, 5, 10, 4, 7};
        int quantidade = 0;
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 7) {
                quantidade++;
            }
        }
        System.out.println("Notas maiores ou iguais a 7: " + quantidade);
    }

    static void miniDesafio() {
        Scanner sc = new Scanner(System.in);
        String[] nomes = {"Ana", "Bia", "Carla", "Duda", "Eva"};

        System.out.print("Digite um nome: ");
        String nomeBuscado = sc.nextLine();

        int posicao = -1;
        for (int i = 0; i < nomes.length; i++) {
            if (nomes[i].equalsIgnoreCase(nomeBuscado)) {
                posicao = i;
                break;
            }
        }

        if (posicao == -1) {
            System.out.println("Esse nome não está na lista.");
        } else {
            System.out.println("Está na posição " + posicao);
        }
    }
}
