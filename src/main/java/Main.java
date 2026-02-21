import frete.FreteGratis;
import frete.FreteSedex;
import model.Carrinho;
import model.Produto;

public class Main {
    public static void main(String[] args) {
        var p1 = new Produto("Iphone",5000.00,0.5);
        var p2 = new Produto("Geladeira",2500.90,60);

        Carrinho carrinho = Carrinho.getInstance();

        carrinho.adicionarProduto(p1);
        carrinho.adicionarProduto(p2);

        carrinho.setFrete(new FreteSedex());
        System.out.println("Valor Sedex: " + carrinho.calcularValorTotal());
        carrinho.setFrete(new FreteGratis());
        System.out.println("Valor Grátis: " + carrinho.calcularValorTotal());
        
        
    }
}
