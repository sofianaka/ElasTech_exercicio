package decorator;

public class MainDecorator {
    public static void main(String[] args) {
        Acai acaiGranola = new Granola(new AcaiSimples());
        System.out.println(acaiGranola.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", acaiGranola.getPreco());

        System.out.println();

        Acai acaiGranolaMorango = new Morango(new Granola(new AcaiSimples()));
        System.out.println(acaiGranolaMorango.getDescricao());
        System.out.printf("Preço: R$ %.2f%n", acaiGranolaMorango.getPreco());
    }
}