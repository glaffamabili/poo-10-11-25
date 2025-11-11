package application;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Exemplo de pagamento por cartão
        PagamentoCartaoCredito cartao = new PagamentoCartaoCredito(
                150.0,
                "Compra teste",
                "4111 1111 1111 1111",
                "JOAO SILVA",
                "12/26",
                "123",
                5
        );

        cartao.exibirDetalhesPagamento();
        boolean aprovada = cartao.processar();
        System.out.println("Aprovada? " + aprovada);
        System.out.println(cartao.obterStatusProcessamento());
        System.out.println("Prioridade atual: " + cartao.obterNivelPrioridade());
        cartao.definirPrioridade(8);
        System.out.println();

        // Exemplo de boleto
        PagamentoBoleto boleto = new PagamentoBoleto(
                500.0,
                "Pagamento de serviço",
                "12345678000199",
                LocalDate.now().plusDays(5)
        );

        boleto.exibirDetalhesPagamento();
        boolean gerado = boleto.processar();
        System.out.println("Gerado? " + gerado);
        System.out.println(boleto.obterStatusProcessamento());
        System.out.println("Linha digitavel: " + boleto.getLinhaDigitavel());
        System.out.println("Rastreamento: " + boleto.obterCodigoRastreamento());
        System.out.println("Status rastreamento: " + boleto.verificarStatusRastreamento());
    }
}
