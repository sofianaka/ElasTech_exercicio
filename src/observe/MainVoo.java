package observe;


public class MainVoo {
    public static void main(String[] args) {
        // Questão 4c
        Voo voo1 = new Voo();
        voo1.adicionarObservador(new Passageiro());
        voo1.mudarStatus("Embarque iniciado");

        System.out.println();

        // Questão 5
        Voo voo2 = new Voo();
        voo2.adicionarObservador(new Passageiro());
        voo2.adicionarObservador(new PainelAeroporto());
        voo2.mudarStatus("Atrasado");
    }
}