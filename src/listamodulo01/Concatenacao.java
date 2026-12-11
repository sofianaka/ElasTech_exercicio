package listamodulo01;

public class Concatenacao {
    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        miniDesafio();
    }

    static void exercicio1() {
        String nome = "Ana";
        int idade = 28;
        System.out.println(nome + " tem " + idade + " anos.");
    }

    static void exercicio2() {
        double nota1 = 8.0;
        double nota2 = 7.0;
        double media = (nota1 + nota2) / 2;
        System.out.printf("Média: %.2f%n", media);
    }

    static void exercicio3() {
        double preco = 49.9;
        System.out.printf("Preço: R$ %.2f%n", preco);
    }

    static void exercicio4() {
        String nome = "Sofia";
        int idade = 21;
        double altura = 1.60;
        System.out.printf("Nome: %s | Idade: %d | Altura: %.2f%n", nome, idade, altura);
    }

    static void miniDesafio() {
        double total = 0;

        String produto1 = "Arroz";
        double preco1 = 5.50;
        total += preco1;

        String produto2 = "Feijão";
        double preco2 = 8.90;
        total += preco2;

        String produto3 = "Café";
        double preco3 = 15.75;
        total += preco3;

        System.out.println("===== RECIBO =====");
        System.out.printf("%s: R$ %.2f%n", produto1, preco1);
        System.out.printf("%s: R$ %.2f%n", produto2, preco2);
        System.out.printf("%s: R$ %.2f%n", produto3, preco3);
        System.out.printf("Total: R$ %.2f%n", total);
    }
}
