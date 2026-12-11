package lambda;


public class Exercicio2 {
    public static void main(String[] args) {
        Impressora maiusculo = texto -> System.out.println(texto.toUpperCase());
        Impressora minusculo = texto -> System.out.println(texto.toLowerCase());

        maiusculo.imprimir("Olá, Mundo");
        minusculo.imprimir("Olá, Mundo");
    }
}