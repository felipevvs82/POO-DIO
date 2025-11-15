public class BancoApp {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Felipe Villa Verde", "123.456.789-00");

        Conta contaCorrente = new ContaCorrente("0001-CC", cliente, 1000.0);
        Conta contaSalario = new ContaSalario("0002-CS", cliente, 500.0);
        Conta contaPoupanca = new ContaPoupanca("0003-CP", cliente, 2000.0);
        Conta contaInvestimento = new ContaInvestimento("0004-CI", cliente, 10000.0);

        System.out.println("--- Situação inicial ---");
        System.out.println(contaCorrente);
        System.out.println(contaSalario);
        System.out.println(contaPoupanca);
        System.out.println(contaInvestimento);

        System.out.println("\n--- Saques válidos ---");
        contaCorrente.sacar(200.0);
        contaPoupanca.sacar(500.0);

        System.out.println("\n--- Tentativas de saque com saldo insuficiente ---");
        contaCorrente.sacar(10000.0);
        contaSalario.sacar(600.0);
        contaInvestimento.sacar(20000.0);

        System.out.println("\n--- Situação final ---");
        System.out.println(contaCorrente);
        System.out.println(contaSalario);
        System.out.println(contaPoupanca);
        System.out.println(contaInvestimento);
    }
}
