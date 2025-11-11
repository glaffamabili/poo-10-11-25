package application;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Pagamento {
    private final String idTransacao;
    private final double valor;
    private final LocalDateTime dataHora;
    private final String descricao;
    private String status; // protected setter via método protegido

    public Pagamento(double valor, String descricao) {
        this.idTransacao = gerarIdUnico();
        this.valor = valor;
        this.descricao = descricao;
        this.dataHora = LocalDateTime.now();
        this.status = "Pendente";
    }

    public String getIdTransacao() {
        return idTransacao;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getStatus() {
        return status;
    }

    public void exibirDetalhesPagamento() {
        System.out.println("ID: " + idTransacao);
        System.out.println("Valor: " + valor);
        System.out.println("DataHora: " + dataHora);
        System.out.println("Descricao: " + descricao);
        System.out.println("Status: " + status);
    }

    protected void setStatus(String status) {
        this.status = status;
    }

    protected String gerarIdUnico() {
        return UUID.randomUUID().toString();
    }

    public abstract boolean autenticar();
    public abstract boolean validarDados();
}
