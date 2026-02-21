package frete;

public class FreteGratis implements CalculadoraFrete{
    @Override
    public double calcular(double peso) {
        return peso * 0;
    }
}
