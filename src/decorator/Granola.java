package decorator;

public class Granola extends AcaiDecorator {

    public Granola(Acai acai) {
        super(acai);
    }

    public String getDescricao() {
        return acaiEmbrulhado.getDescricao() + " + Granola";
    }

    public double getPreco() {
        return acaiEmbrulhado.getPreco() + 3.00;
    }
}