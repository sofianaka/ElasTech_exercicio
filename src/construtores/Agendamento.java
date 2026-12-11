package construtores;

public class Agendamento {
    private String nomePet;
    private String servico;
    private String horario;
    private boolean perfume;
    private boolean laco;
    private boolean hidratacao;
    private String observacao;
    private double desconto;

    public Agendamento(String nomePet, String servico, String horario,
                       boolean perfume, boolean laco, boolean hidratacao,
                       String observacao, double desconto) {
        this.nomePet = nomePet;
        this.servico = servico;
        this.horario = horario;
        this.perfume = perfume;
        this.laco = laco;
        this.hidratacao = hidratacao;
        this.observacao = observacao;
        this.desconto = desconto;
    }

    public void mostrar() {
        System.out.println("Pet: " + nomePet);
        System.out.println("Serviço: " + servico);
        System.out.println("Horário: " + horario);
        System.out.println("Perfume: " + (perfume ? "sim" : "não"));
        System.out.println("Laço: " + (laco ? "sim" : "não"));
        System.out.println("Hidratação: " + (hidratacao ? "sim" : "não"));
        System.out.println("Observação: " + (observacao.isEmpty() ? "nenhuma" : observacao));
        System.out.printf("Desconto: %.0f%%%n", desconto * 100);
        System.out.println("--------------------");
    }
}
