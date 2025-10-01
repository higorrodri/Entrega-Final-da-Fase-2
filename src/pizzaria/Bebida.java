package pizzaria;

public class Bebida extends ItemCardapio {
    private int volumeMl; 

    public Bebida(int codigo, String nome, double preco, int volumeMl) {
        super(codigo, nome, preco);
        this.volumeMl = volumeMl;
    }

    @Override
    public String exibirDetalhes() {
        return super.toString() + " | Volume: " + volumeMl + "ml";
    }
}