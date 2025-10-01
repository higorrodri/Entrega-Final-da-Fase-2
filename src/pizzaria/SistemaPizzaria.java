package pizzaria;

import excecoes.ItemNaoEncontradoException;
import excecoes.CodigoDuplicadoException; 
import java.util.ArrayList;
import java.util.List;

public class SistemaPizzaria { 
    private List<ItemCardapio> cardapio;

    public SistemaPizzaria() {
        cardapio = new ArrayList<>();
        
        
        cardapio.add(new Pizza(1, "Mussarela", 42.00, TipoPizza.TRADICIONAL, "Média"));
        cardapio.add(new Pizza(2, "Quatro Queijos", 55.00, TipoPizza.ESPECIAL, "Grande"));
        cardapio.add(new Pizza(3, "Chocolate com Morango", 38.00, TipoPizza.DOCE, "Média"));
        cardapio.add(new Bebida(4, "Refrigerante 2L", 12.00, 2000));
        cardapio.add(new Bebida(5, "Suco de Laranja 500ml", 7.50, 500));
    }

    
    public void mostrarCardapio() { 
        System.out.println("\n===== CARDÁPIO PIZZARIA =====");
        for (ItemCardapio item : cardapio) {
            System.out.println(item.exibirDetalhes()); 
        }
        System.out.println("=============================\n");
    }
    
   
    public void adicionarItem(ItemCardapio novoItem) throws CodigoDuplicadoException {
        for (ItemCardapio item : cardapio) {
            if (item.getCodigo() == novoItem.getCodigo()) {
                
                throw new CodigoDuplicadoException("O código " + novoItem.getCodigo() + " já está em uso por: " + item.getNome());
            }
        }
        
        cardapio.add(novoItem);
    }

    public ItemCardapio buscarItemPorCodigo(int codigo) throws ItemNaoEncontradoException {
        for (ItemCardapio item : cardapio) {
            if (item.getCodigo() == codigo) {
                return item;
            }
        }
        throw new ItemNaoEncontradoException("Item com código " + codigo + " não encontrado.");
    }
}