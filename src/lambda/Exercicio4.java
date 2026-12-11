package lambda;

public class Exercicio4 {
    public static void main(String[] args) {
        repetir(() -> System.out.println("oi"));
    }

    static void repetir(Acao acao) {
        acao.executar();
        acao.executar();
    }
}