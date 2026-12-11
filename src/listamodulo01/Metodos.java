package listamodulo01;

public class Metodos {
    public static void main(String[] args) {
        mostrarBoasVindas();

        saudacao("Ana");
        saudacao("Bia");
        saudacao("Carla");

        System.out.println("Dobro de 7: " + dobro(7));

        System.out.printf("Média: %.2f%n", calcularMedia(8.5, 7.0));

        int numero = 10;
        if (ehPar(numero)) {
            System.out.println(numero + " é par");
        } else {
            System.out.println(numero + " é ímpar");
        }

        System.out.println("Soma de 2 números: " + somar(3, 4));
        System.out.println("Soma de 3 números: " + somar(3, 4, 5));

        // mini-desafio
        liberarEntrada(16);
        liberarEntrada(20);
    }

    static void mostrarBoasVindas() {
        System.out.println("Bem-vinda!");
    }

    static void saudacao(String nome) {
        System.out.println("Olá, " + nome + "!");
    }

    static int dobro(int numero) {
        return numero * 2;
    }

    static double calcularMedia(double n1, double n2) {
        return (n1 + n2) / 2;
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    static int somar(int a, int b) {
        return a + b;
    }

    static int somar(int a, int b, int c) {
        return a + b + c;
    }

    static boolean ehMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    static void liberarEntrada(int idade) {
        if (ehMaiorDeIdade(idade)) {
            System.out.println("Entrada liberada.");
        } else {
            System.out.println("Entrada não permitida.");
        }
    }
}
