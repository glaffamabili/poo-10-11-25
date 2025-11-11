package application;

public class PagamentoCartaoCredito extends Pagamento implements Priorizavel, Processavel {
    private final String numeroCartao;
    private final String titularCartao;
    private final String validadeCartao; // MM/AA ou MM/YYYY
    private final String cvv;
    private int nivelPrioridade;

    public PagamentoCartaoCredito(double valor, String descricao,
                                  String numeroCartao, String titularCartao,
                                  String validadeCartao, String cvv, int prioridade) {
        super(valor, descricao);
        this.numeroCartao = numeroCartao;
        this.titularCartao = titularCartao;
        this.validadeCartao = validadeCartao;
        this.cvv = cvv;
        this.nivelPrioridade = Math.max(1, Math.min(10, prioridade));
    }

    public String getNumeroCartao() { return numeroCartao; }
    public String getTitularCartao() { return titularCartao; }
    public String getValidadeCartao() { return validadeCartao; }
    public String getCvv() { return cvv; }

    @Override
    public boolean autenticar() {
        // autenticação simples: cvv tem 3 ou 4 dígitos e validade não está vazia
        if (cvv == null || !(cvv.length() == 3 || cvv.length() == 4)) return false;
        if (validadeCartao == null || validadeCartao.trim().isEmpty()) return false;
        return true;
    }

    @Override
    public boolean validarDados() {
        // validação simples: número tem entre 13 e 19 caracteres (não implementa Luhn)
        if (numeroCartao == null) return false;
        String digits = numeroCartao.replaceAll("\\s+", "");
        return digits.length() >= 13 && digits.length() <= 19;
    }

    @Override
    public int obterNivelPrioridade() {
        return nivelPrioridade;
    }

    @Override
    public void definirPrioridade(int nivel) {
        if (nivel >= 1 && nivel <= 10) {
            this.nivelPrioridade = nivel;
            System.out.println("Prioridade redefinida para: " + nivel);
        } else {
            System.out.println("Nível de prioridade inválido (1-10).");
        }
    }

    @Override
    public boolean processar() {
        System.out.println("Iniciando processamento do cartão...");
        if (!validarDados()) {
            setStatus("Rejeitado: Dados inválidos");
            return false;
        }
        if (!autenticar()) {
            setStatus("Rejeitado: Falha na autenticação");
            return false;
        }

        // Simulação simples de gateway: valores <= 10000 aprovados, >10000 rejeitado
        if (getValor() <= 10000) {
            setStatus("Pagamento Aprovado");
            return true;
        } else {
            setStatus("Rejeitado: Valor acima do limite");
            return false;
        }
    }

    @Override
    public String obterStatusProcessamento() {
        return "Cartão - " + getStatus();
    }
}
