package lambda;


public class Exercicio3 {
    public static void main(String[] args) {
        Calculo soma = (a, b) -> a + b;
        Calculo multiplicacao = (a, b) -> a * b;
        Calculo maior = (a, b) -> a > b ? a : b;

        System.out.println("Soma: " + soma.calcular(4, 7));
        System.out.println("Multiplicação: " + multiplicacao.calcular(4, 7));
        System.out.println("Maior: " + maior.calcular(4, 7));
    }
}