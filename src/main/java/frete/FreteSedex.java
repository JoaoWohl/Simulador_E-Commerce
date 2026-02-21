package frete;

public class FreteSedex implements CalculadoraFrete{

    @Override
    public double calcular(double peso) {
        return peso * 10.00;
    }
}
