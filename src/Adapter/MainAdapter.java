package Adapter;

public class MainAdapter {
    public static void main(String[] args) {
        // Pagamento pagamento = new PayPalAPI(); // não compila: PayPalAPI não implementa Pagamento

        Pagamento pagamento = new PayPalAdapter(new PayPalAPI());
        pagamento.pagar();
    }
}