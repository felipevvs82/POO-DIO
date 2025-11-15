public abstract class Conta {

    private String numero;
    private Cliente cliente;
    protected double saldo;

    public Conta(String numero, Cliente cliente, double saldoInicial) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldoInicial;
    }

    public String getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        this.saldo += valor;
        System.out.println("Depósito de R$ " + valor + " na conta " + numero +
                           ". Saldo atual: R$ " + saldo);
    }

    // NÃO faz validação de saldo aqui.
    // A regra de verificação está no aspecto (AOP).
    public void sacar(double valor) {
        this.saldo -= valor;
        System.out.println("Saque de R$ " + valor + " realizado na conta " + numero +
                           ". Saldo atual: R$ " + saldo);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {" +
                "numero='" + numero + '\'' +
                ", cliente='" + cliente.getNome() + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}
