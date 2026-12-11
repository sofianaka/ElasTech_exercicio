package decorator;

public class Morango extends AcaiDecorator {

    public Morango(Acai acai) {
        super(acai);
    }

    public String getDescricao() {
        return acaiEmbrulhado.getDescricao() + " + Morango";
    }

    public double getPreco() {
        return acaiEmbrulhado.getPreco() + 4.00;
    }
}