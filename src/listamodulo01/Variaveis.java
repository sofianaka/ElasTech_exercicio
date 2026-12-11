package listamodulo01;

public class Variaveis {
    public static void main(String[] args) {
        exercicio1();
        exercicio2();
        exercicio3();
        exercicio4();
        exercicio5();
        miniDesafio();
    }

    static void exercicio1() {
        String nome = "Sofia";
        int idade = 21;
        double altura = 1.60;
        boolean jaProgramou = true;
        System.out.println(nome);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(jaProgramou);
    }

    static void exercicio2() {
        String cidade = "Salvador";
        System.out.println("Eu moro em " + cidade + ".");
    }

    static void exercicio3() {
        String primeiroNome = "Sofia";
        String sobrenome = "Nakamaru";
        System.out.println(primeiroNome + " " + sobrenome);
    }

    static void exercicio4() {
        double preco = 29.90;
        System.out.println("O produto custa R$ " + preco);
    }

    static void exercicio5() {
        boolean temCarteira = true;
        System.out.println("Tem carteira: " + temCarteira);
    }

    static void miniDesafio() {
        int a = 10;
        int b = 20;
        int auxiliar = a;
        a = b;
        b = auxiliar;
        System.out.println("a = " + a + ", b = " + b);
    }
}