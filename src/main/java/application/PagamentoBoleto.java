package application;

import java.time.LocalDate;
import java.util.Random;

public class PagamentoBoleto extends Pagamento implements Processavel, Rastreavel {
    private final String linhaDigitavel;
    private final String cnpjBeneficiario;
    private final LocalDate dataVencimento;
    private final String codigoRastreamento;

    public PagamentoBoleto(double valor, String descricao, String cnpjBeneficiario, LocalDate dataVencimento) {
        super(valor, descricao);
        this.cnpjBeneficiario = cnpjBeneficiario;
        this.dataVencimento = dataVencimento;
        this.linhaDigitavel = gerarLinhaDigitavel();
        this.codigoRastreamento = "BOLETO-" + getIdTransacao();
    }

    public String getLinhaDigitavel() { return linhaDigitavel; }
    public String getCnpjBeneficiario() { return cnpjBeneficiario; }
    public LocalDate getDataVencimento() { return dataVencimento; }

    @Override
    public boolean autenticar() {
        // autenticação simples: linhaDigitavel não nula e tem tamanho razoável
        return linhaDigitavel != null && linhaDigitavel.length() >= 30;
    }

    @Override
    public boolean validarDados() {
        // validação simples: vencimento no futuro ou hoje e CNPJ tem 14 dígitos
        if (dataVencimento == null) return false;
        if (dataVencimento.isBefore(LocalDate.now())) return false;
        if (cnpjBeneficiario == null) return false;
        String digits = cnpjBeneficiario.replaceAll("\\D", "");
        return digits.length() == 14;
    }

    @Override
    public boolean processar() {
        System.out.println("Gerando e registrando boleto...");
        if (!validarDados()) {
            setStatus("Falha na geração: dados inválidos");
            return false;
        }
        if (!autenticar()) {
            setStatus("Falha na geração: autenticação inválida");
            return false;
        }
        // Simula registro: sempre gera com sucesso aqui
        setStatus("Gerado e Registrado");
        return true;
    }

    @Override
    public String obterStatusProcessamento() {
        return "Boleto - " + getStatus();
    }

    @Override
    public String obterCodigoRastreamento() {
        return codigoRastreamento;
    }

    @Override
    public String verificarStatusRastreamento() {
        // cheque simples: se vencido -> "Vencido", se status == "Gerado e Registrado" -> "Aguardando Pagamento"
        if ("Gerado e Registrado".equals(getStatus())) {
            return "Aguardando Pagamento";
        }
        if (dataVencimento.isBefore(LocalDate.now())) {
            return "Vencido";
        }
        return getStatus();
    }

    private String gerarLinhaDigitavel() {
        // geração simples e determinística para exemplo: 47 grupos numéricos concatenados
        Random r = new Random(getIdTransacao().hashCode());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            int part = 10000000 + r.nextInt(90000000);
            sb.append(String.format("%08d", part));
        }
        return sb.toString();
    }
}
