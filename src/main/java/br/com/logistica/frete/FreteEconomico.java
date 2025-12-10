package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;

public class FreteEconomico implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        double valor = (entrega.getPeso() * 1.1) - 5.0;
        return Math.max(valor, 0.0); // Garante que o frete não seja negativo
    }
}