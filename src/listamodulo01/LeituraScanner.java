package listamodulo01;
import java.util.Scanner;
public class LeituraScanner {


        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {
            exercicio1();
            exercicio2();
            exercicio3();
            exercicio4();
            miniDesafio();
        }

        static void exercicio1() {
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.println("Olá, " + nome + "!");
        }

        static void exercicio2() {
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.println("No próximo aniversário você vai fazer " + (idade + 1) + " anos.");
        }

        static void exercicio3() {
            System.out.print("Primeiro número: ");
            int numero1 = sc.nextInt();
            System.out.print("Segundo número: ");
            int numero2 = sc.nextInt();
            System.out.println("Soma: " + (numero1 + numero2));
        }

        static void exercicio4() {
            System.out.print("Altura: ");
            double altura = sc.nextDouble();
            System.out.print("Peso: ");
            double peso = sc.nextDouble();
            System.out.println("Você tem " + altura + " m e pesa " + peso + " kg.");
            sc.nextLine(); // limpa o Enter antes do mini-desafio
        }

        static void miniDesafio() {
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            sc.nextLine(); // limpa o Enter que sobrou

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Cidade: ");
            String cidade = sc.nextLine();

            System.out.println("===== FICHA =====");
            System.out.println("Nome: " + nome);
            System.out.println("Idade: " + idade);
            System.out.println("Cidade: " + cidade);
        }

}
