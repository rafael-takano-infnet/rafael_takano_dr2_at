package br.com.logistica.servico;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.dominio.RegraNegocioException;
import br.com.logistica.frete.CalculadoraFrete;

import java.text.NumberFormat;
import java.util.Locale;

public class EtiquetaService {

    private final CalculadoraFrete calculadoraFrete;

    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        if (calculadoraFrete == null) {
            throw new RegraNegocioException("Estratégia de frete não pode ser nula.");
        }
        this.calculadoraFrete = calculadoraFrete;
    }

    public String gerarEtiqueta(Entrega entrega) {
        double valor = calculadoraFrete.calcular(entrega);
        return "ETIQUETA:\n" +
                "Destinatário: " + entrega.getDestinatario() + "\n" +
                "Endereço: " + entrega.getEndereco() + "\n" +
                "Valor: " + formatarMoeda(valor);
    }

    private String formatarMoeda(double valor) {
        return NumberFormat.getCurrencyInstance(new Locale("pt", "BR")).format(valor);
    }
}