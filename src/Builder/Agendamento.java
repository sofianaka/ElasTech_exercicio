package Builder;
import lombok.Builder;

@Builder
public class Agendamento {
    private String nomePet;
    private String servico;
    private String horario;
    private boolean perfume;
    private boolean laco;
    private boolean hidratacao;

    @Builder.Default
    private String observacao = "";

    private double desconto;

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
