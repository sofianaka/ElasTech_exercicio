package listamodulo01;

public class ClassesObjetos {
    public static void main(String[] args) {
        exercicio1e2();
        exercicio3();
        exercicio4();
        miniDesafio();
    }

    static void exercicio1e2() {
        Pet mel = new Pet();
        mel.nome = "Mel";
        mel.raca = "Vira-lata";
        mel.peso = 8.5;

        Pet thor = new Pet();
        thor.nome = "Thor";
        thor.raca = "Labrador";
        thor.peso = 30.2;

        System.out.println("Nome: " + mel.nome);
        System.out.println("Raça: " + mel.raca);
        System.out.printf("Peso: %.1f kg%n", mel.peso);
        System.out.println();
        System.out.println("Nome: " + thor.nome);
        System.out.println("Raça: " + thor.raca);
        System.out.printf("Peso: %.1f kg%n", thor.peso);
    }

    static void exercicio3() {
        Produto caderno = new Produto();
        caderno.nome = "Caderno";
        caderno.preco = 12.50;
        caderno.quantidade = 40;

        double valorEstoque = caderno.preco * caderno.quantidade;
        System.out.printf("Valor total em estoque de %s: R$ %.2f%n", caderno.nome, valorEstoque);
    }

    static void exercicio4() {
        Aluna aluna = new Aluna();
        aluna.nome = "Sofia";
        aluna.nota1 = 8.5;
        aluna.nota2 = 9.0;
        aluna.media = (aluna.nota1 + aluna.nota2) / 2;

        System.out.println("Aluna: " + aluna.nome);
        System.out.printf("Nota 1: %.1f%n", aluna.nota1);
        System.out.printf("Nota 2: %.1f%n", aluna.nota2);
        System.out.printf("Média: %.2f%n", aluna.media);
    }

    static void miniDesafio() {
        Jogadora jogadora1 = new Jogadora();
        jogadora1.nome = "Marta";
        jogadora1.pontos = 85;

        Jogadora jogadora2 = new Jogadora();
        jogadora2.nome = "Formiga";
        jogadora2.pontos = 92;

        Jogadora jogadora3 = new Jogadora();
        jogadora3.nome = "Cristiane";
        jogadora3.pontos = 78;

        String nomeVencedora = jogadora1.nome;
        int maiorPontuacao = jogadora1.pontos;

        if (jogadora2.pontos > maiorPontuacao) {
            maiorPontuacao = jogadora2.pontos;
            nomeVencedora = jogadora2.nome;
        }
        if (jogadora3.pontos > maiorPontuacao) {
            maiorPontuacao = jogadora3.pontos;
            nomeVencedora = jogadora3.nome;
        }

        System.out.println("Maior pontuação: " + nomeVencedora + " (" + maiorPontuacao + " pontos)");
    }
}
