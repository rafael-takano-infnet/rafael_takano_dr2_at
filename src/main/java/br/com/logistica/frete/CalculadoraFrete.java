package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;

public interface CalculadoraFrete {
    double calcular(Entrega entrega);
}