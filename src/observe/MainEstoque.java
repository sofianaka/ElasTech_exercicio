package observe;
public class MainEstoque {
    public static void main(String[] args) {
        Estoque estoque = new Estoque();
        estoque.adicionarObservador(new RegistroEstoque());

        estoque.setQuantidade(50);
        estoque.setQuantidade(30);
    }
}