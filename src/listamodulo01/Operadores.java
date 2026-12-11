package listamodulo01;

public class Operadores {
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
        int a = 15;
        int b = 4;
        System.out.println("Soma: " + (a + b));
        System.out.println("Subtração: " + (a - b));
        System.out.println("Multiplicação: " + (a * b));
        System.out.println("Divisão: " + (a / b));
        System.out.println("Resto: " + (a % b));
    }

    static void exercicio2() {
        double saldo = 1000;
        saldo += 250;
        saldo -= 380;
        System.out.println("Saldo final: " + saldo);
    }

    static void exercicio3() {
        int a = 10;
        int b = 10;
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a >= b: " + (a >= b));
    }

    static void exercicio4() {
        int idade = 20;
        boolean temCarteira = true;
        System.out.println("Pode dirigir: " + (idade >= 18 && temCarteira));
    }

    static void exercicio5() {
        int numero = 17;
        System.out.println("Resto da divisão por 2: " + (numero % 2));
    }

    static void exercicio6() {
        int quantidade = 3;
        double precoArroz = 5.50;
        double total = quantidade * precoArroz;
        System.out.println("Total da compra: R$ " + total);
    }

    static void miniDesafio() {
        int numero = 30;
        boolean ehDivisivelPor3e5 = numero % 3 == 0 && numero % 5 == 0;
        System.out.println(numero + " é divisível por 3 e por 5? " + ehDivisivelPor3e5);
    }
}
