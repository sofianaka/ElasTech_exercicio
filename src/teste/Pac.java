package teste;

public class Pac implements Frete{

    @Override
    public  double   calcular_frete(double peso){
        return 10.0+(2.0)*peso;
    }

}
