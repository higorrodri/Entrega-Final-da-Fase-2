package pizzaria;

public class Pizza extends ItemCardapio {
    private TipoPizza tipo;
    private String tamanho; 

    public Pizza(int codigo, String nome, double preco, TipoPizza tipo, String tamanho) {
        super(codigo, nome, preco);
        this.tipo = tipo;
        this.tamanho = tamanho;
    }

    @Override
    public String exibirDetalhes() {
        return super.toString() + " | Tipo: " + tipo + " | Tam.: " + tamanho;
    }
}