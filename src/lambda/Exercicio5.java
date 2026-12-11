package lambda;


public class Exercicio5 {
    public static void main(String[] args) {
        mostrarResultado(n -> n * 2, 5);
        mostrarResultado(n -> n * n, 5);
        mostrarResultado(n -> -n, 5);
    }

    static void mostrarResultado(Operacao op, int valor) {
        System.out.println(op.aplicar(valor));
    }
}