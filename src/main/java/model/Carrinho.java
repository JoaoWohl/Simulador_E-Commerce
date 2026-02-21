package model;

import frete.CalculadoraFrete;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private static Carrinho carrinho;
    private List<Produto> produtosList = new ArrayList<>();
    private CalculadoraFrete frete;

    private Carrinho(){}

    public static Carrinho getInstance(){
        if(carrinho == null){
            carrinho = new Carrinho();
        }
        return carrinho;
    }

    public void setFrete(CalculadoraFrete frete) {
        this.frete = frete;
    }

    public void adicionarProduto(Produto produto){
        produtosList.add(produto);
    }

    public double calcularTotalItens(){
        return produtosList.stream().mapToDouble(Produto::getPrice).sum();
    }

    public double calcularPesoTotal(){
        return  produtosList.stream().mapToDouble(Produto::getPeso).sum();
    }

    public double calcularFreteTotal() {
        if(frete == null) return 0;
        return frete.calcular(this.calcularPesoTotal());
    }

    public double calcularValorTotal(){
        return this.calcularTotalItens() + this.calcularFreteTotal();
    }
}