package listamodulo01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Excecoes {
        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            exercicio1();
            exercicio2();
            exercicio3();
            exercicio4();
            exercicio5();
            miniDesafio();
        }

        static void exercicio1() {
            System.out.print("Primeiro número: ");
            int numero1 = sc.nextInt();
            System.out.print("Segundo número: ");
            int numero2 = sc.nextInt();
            try {
                System.out.println("Resultado: " + (numero1 / numero2));
            } catch (ArithmeticException e) {
                System.out.println("Não dá pra dividir por zero!");
            }
        }

        static void exercicio2() {
            double[] notas = {8.0, 6.5, 10.0, 7.0, 9.5};
            System.out.print("Posição (0 a 4): ");
            int posicao = sc.nextInt();
            try {
                System.out.println("Nota: " + notas[posicao]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Posição inválida!");
            }
        }

        static void exercicio3() {
            System.out.print("Idade: ");
            try {
                int idade = sc.nextInt();
                System.out.println("Idade: " + idade);
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                sc.nextLine(); // descarta o texto digitado
            }
        }

        static void exercicio4() {
            String nome = null;
            try {
                System.out.println(nome.length());
            } catch (NullPointerException e) {
                System.out.println("Erro: a variável nome está nula.");
            }
        }

        static void exercicio5() {
            String[] nomes = {"Ana", "Bia", "Carla"};
            try {
                System.out.println(nomes[5]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.println("O programa continua funcionando.");
        }

        static void miniDesafio() {
            int[] numeros = {1, 2, 3};
            String texto = null;

            // teste 1 = divisão por zero, 2 = posição inválida, 3 = genérico
            for (int teste = 1; teste <= 3; teste++) {
                try {
                    if (teste == 1) {
                        System.out.println(10 / 0);
                    } else if (teste == 2) {
                        System.out.println(numeros[10]);
                    } else {
                        System.out.println(texto.length());
                    }
                } catch (ArithmeticException e) {
                    System.out.println("Teste " + teste + ": caiu no catch de divisão por zero");
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Teste " + teste + ": caiu no catch de posição inválida");
                } catch (Exception e) {
                    System.out.println("Teste " + teste + ": caiu no catch genérico (" + e.getClass().getSimpleName() + ")");
                }
            }
        }
}
