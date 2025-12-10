package br.com.logistica;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.frete.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculoFreteTest {

    @Test
    void deveCalcularFreteExpressoCorretamente() {
        Entrega entrega = new Entrega("João", "Rua A", 10.0);
        CalculadoraFrete estrategia = new FreteExpresso();

        assertEquals(25.0, estrategia.calcular(entrega), 0.01);
    }

    @Test
    void deveCalcularFretePadraoCorretamente() {
        Entrega entrega = new Entrega("Maria", "Rua B", 10.0);
        CalculadoraFrete estrategia = new FretePadrao();

        assertEquals(12.0, estrategia.calcular(entrega), 0.01);
    }

    @Test
    void deveCalcularFreteEconomicoCorretamente() {
        Entrega entrega = new Entrega("Jose", "Rua C", 10.0);
        CalculadoraFrete estrategia = new FreteEconomico();

        assertEquals(6.0, estrategia.calcular(entrega), 0.01);
    }
}