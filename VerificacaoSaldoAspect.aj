import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public aspect VerificacaoSaldoAspect {

    // Intercepta qualquer execução de sacar(double) em Conta e subclasses (Conta+)
    pointcut operacaoSaque(Conta conta, double valor) :
        execution(void Conta+.sacar(double)) &&
        this(conta) &&
        args(valor);

    // Advice around: envolve a chamada do método sacar
    void around(Conta conta, double valor) : operacaoSaque(conta, valor) {

        if (valor <= 0) {
            System.err.println("[LOG ERRO] Valor de saque inválido: " + valor);
            return;
        }

        if (conta.getSaldo() >= valor) {
            // Saldo suficiente: segue o fluxo normal
            proceed(conta, valor);
        } else {
            // Saldo insuficiente: bloqueia saque e registra log
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

            System.err.println("[LOG ERRO] " + timestamp +
                    " | Saldo insuficiente para saque." +
                    " Conta: " + conta.getNumero() +
                    " | Titular: " + conta.getCliente().getNome() +
                    " | Saldo atual: R$ " + conta.getSaldo() +
                    " | Valor solicitado: R$ " + valor);
        }
    }
}
