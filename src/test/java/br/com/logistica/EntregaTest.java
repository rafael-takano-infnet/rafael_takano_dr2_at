package br.com.logistica;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.dominio.RegraNegocioException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntregaTest {

    @Test
    void naoDeveCriarEntregaComPesoNegativo() {
        assertThrows(RegraNegocioException.class, () -> {
            new Entrega("Teste", "Rua X", -1.0);
        });
    }

    @Test
    void naoDeveCriarEntregaSemDestinatario() {
        assertThrows(RegraNegocioException.class, () -> {
            new Entrega("", "Rua X", 10.0);
        });
    }
}