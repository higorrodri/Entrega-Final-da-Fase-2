package pizzaria;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ItemCardapio> itens;

    public Pedido() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemCardapio item) {
        this.itens.add(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemCardapio item : itens) {
            total += item.getPreco();
        }
        return total;
    }

    public void exibirPedido() {
        if (itens.isEmpty()) {
            System.out.println("Seu pedido está vazio.");
            return;
        }
        
        System.out.println("\nITENS NO SEU PEDIDO");
        for (ItemCardapio item : itens) {
            System.out.println(item.toString());
        }
       
        System.out.println("TOTAL A PAGAR: R$ " + String.format("%.2f", calcularTotal()));
        
    }
}