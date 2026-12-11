package streams;

import java.util.List;

public class StreamExercicio3 {
    public static void main(String[] args) {
        List<String> cidades = List.of("Salvador", "Belém", "São Paulo", "Recife", "Santarém");

        long quantidade = cidades.stream()
                .filter(cidade -> cidade.startsWith("S"))
                .count();

        System.out.println("Cidades que começam com S: " + quantidade);
    }
}