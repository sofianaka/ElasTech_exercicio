package teste;

public class Sedex implements Frete {

    @Override
    public  double   calcular_frete(double peso){
        return 20.0+(5.0)*peso;
    }
}
