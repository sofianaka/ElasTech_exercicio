package teste;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Sedex sed = new Sedex();
        RetiradaNaLoja ret = new RetiradaNaLoja();
        Pac pac = new Pac();
        Motoboy mot = new Motoboy();

       finalizarCompra(20,2,sed);
       finalizarCompra(30,3,ret);
       finalizarCompra(20,3,pac);
       finalizarCompra(20,2,mot);

       List<Frete> opcaao= new ArrayList<>(List.of(new Sedex(), new Pac(), new Motoboy(), new RetiradaNaLoja()));

       double mais_barato = fretemaisBarato(opcaao,20);

       System.out.println("Frete mais barato "+mais_barato);
    }

    public static void finalizarCompra(double valor,double peso,Frete frete){

        double final_comp = frete.calcular_frete(peso);

        double total  = valor+final_comp;

        System.out.println("Frete: R$ "+ final_comp+" | Total: R$ "+ total);


    }

    public  static double fretemaisBarato(List<Frete>fretes, double peso){
        double menor_frete = fretes.get(0).calcular_frete(peso);

        for(Frete f: fretes){
            double valor = f.calcular_frete(peso);
            if(valor<menor_frete){
                menor_frete = valor;
            }
        }


        return menor_frete;
    }
}
