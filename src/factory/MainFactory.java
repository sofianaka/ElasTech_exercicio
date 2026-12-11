package factory;

public class MainFactory {
    public static void main(String[] args) {
        Animal cachorro = AnimalFactory.getAnimal("cachorro");
        Animal gato = AnimalFactory.getAnimal("gato");

        cachorro.emitirSom();
        gato.emitirSom();
    }
}
