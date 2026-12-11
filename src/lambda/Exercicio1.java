package lambda;

public class Exercicio1 {
    public static void main(String[] args) {
        Saudacao saudacao = () -> System.out.println("oi");
        saudacao.executar();
    }
}
