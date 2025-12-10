package br.com.logistica;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.frete.FreteExpresso;
import br.com.logistica.frete.FretePadrao;
import br.com.logistica.servico.EtiquetaService;

public class Main {
    public static void main(String[] args) {
        try {

            System.out.println("=== TESTE MANUAL DE ENTREGA ===");
            Entrega entregaLivro = new Entrega("João Silva", "Av. Paulista, 1000", 2.5);

            EtiquetaService servico = new EtiquetaService(new FreteExpresso());

            String etiqueta = servico.gerarEtiqueta(entregaLivro);
            System.out.println(etiqueta);

            System.out.println("\n--------------------------------\n");

            Entrega entregaGeladeira = new Entrega("Maria Souza", "Rua das Flores, 50", 60.0);
            EtiquetaService servicoPadrao = new EtiquetaService(new FretePadrao());

            System.out.println(servicoPadrao.gerarEtiqueta(entregaGeladeira));

        } catch (Exception e) {
            System.err.println("Erro no sistema: " + e.getMessage());
        }
    }
}