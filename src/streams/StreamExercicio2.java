package streams;

import java.util.List;

public class StreamExercicio2 {
    public static void main(String[] args) {
        List<String> frutas = List.of("maçã", "banana", "uva", "açaí");

        frutas.stream()
                .map(fruta -> fruta.toUpperCase())
                .forEach(fruta -> System.out.println(fruta));
    }
}