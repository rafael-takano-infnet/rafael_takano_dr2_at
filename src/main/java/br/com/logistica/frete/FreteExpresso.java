package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;

public class FreteExpresso implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        return (entrega.getPeso() * 1.5) + 10.0;
    }
}