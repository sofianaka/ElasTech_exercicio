package listamodulo01;
import java.util.InputMismatchException;
import java.util.Scanner;
public class CatalogoFilmes {

    static Scanner sc = new Scanner(System.in);
    static Filme[] filmes = new Filme[5];
    static int total = 0;

    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 5) {
            System.out.println();
            System.out.println("=== MEU CATÁLOGO ===");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Listar filmes");
            System.out.println("3 - Buscar por título");
            System.out.println("4 - Estatísticas");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números!");
                sc.nextLine();
                opcao = 0;
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarFilme();
                    break;
                case 2:
                    listarFilmes();
                    break;
                case 3:
                    buscarPorTitulo();
                    break;
                case 4:
                    mostrarEstatisticas();
                    break;
                case 5:
                    System.out.println("Até a próxima sessão!");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    static void cadastrarFilme() {
        if (total >= filmes.length) {
            System.out.println("Catálogo cheio! Não dá pra cadastrar mais filmes.");
            return;
        }

        Filme filme = new Filme();

        System.out.print("Título: ");
        filme.titulo = sc.nextLine();

        System.out.print("Gênero: ");
        filme.genero = sc.nextLine().toUpperCase();

        System.out.print("Nota (0 a 10): ");
        try {
            filme.nota = sc.nextDouble();
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Nota inválida! Cadastro cancelado.");
            sc.nextLine();
            return;
        }

        filme.classificacao = classificar(filme.nota);

        filmes[total] = filme;
        total++;
        System.out.println("Filme cadastrado!");
    }

    static String classificar(double nota) {
        if (nota >= 8) {
            return "Ótimo";
        } else if (nota >= 5) {
            return "Bom";
        } else {
            return "Ruim";
        }
    }

    static void listarFilmes() {
        if (total == 0) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        for (int i = 0; i < total; i++) {
            mostrarFilme(filmes[i]);
        }
    }

    static void mostrarFilme(Filme filme) {
        System.out.printf("%s [%s] - Nota %.1f - %s%n",
                filme.titulo, filme.genero, filme.nota, filme.classificacao);
    }

    static void buscarPorTitulo() {
        System.out.print("Título: ");
        String tituloBuscado = sc.nextLine().trim();

        for (int i = 0; i < total; i++) {
            if (filmes[i].titulo.equalsIgnoreCase(tituloBuscado)) {
                mostrarFilme(filmes[i]);
                return;
            }
        }
        System.out.println("Filme não encontrado.");
    }

    static void mostrarEstatisticas() {
        if (total == 0) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        double soma = 0;
        int posicaoMelhor = 0;
        int quantidadeOtimos = 0;

        for (int i = 0; i < total; i++) {
            soma += filmes[i].nota;
            if (filmes[i].nota > filmes[posicaoMelhor].nota) {
                posicaoMelhor = i;
            }
            if (filmes[i].classificacao.equals("Ótimo")) {
                quantidadeOtimos++;
            }
        }

        double media = soma / total;

        System.out.println("Total de filmes: " + total);
        System.out.printf("Média das notas: %.2f%n", media);
        System.out.println("Melhor filme: " + filmes[posicaoMelhor].titulo);
        System.out.println("Filmes ótimos: " + quantidadeOtimos + " de " + total);
    }
}
