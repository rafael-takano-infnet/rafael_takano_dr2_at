package br.com.logistica.dominio;

public final class Entrega {

    private final String destinatario;
    private final String endereco;
    private final double peso;

    public Entrega(String destinatario, String endereco, double peso) {
        validarDados(destinatario, endereco, peso);
        this.destinatario = destinatario;
        this.endereco = endereco;
        this.peso = peso;
    }

    private void validarDados(String destinatario, String endereco, double peso) {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new RegraNegocioException("O destinatário é obrigatório.");
        }
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new RegraNegocioException("O endereço é obrigatório.");
        }
        if (peso <= 0) {
            throw new RegraNegocioException("O peso deve ser maior que zero.");
        }
    }

    public String getDestinatario() { return destinatario; }
    public String getEndereco() { return endereco; }
    public double getPeso() { return peso; }
}