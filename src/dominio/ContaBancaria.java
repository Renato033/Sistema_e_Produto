package dominio;

public class ContaBancaria {

    private String titular;
    private int numeroConta;
    private double saldo;

    // 2 - SETTERS

    public void setTitular(String titular) {

        if (titular != null && !titular.trim().isEmpty()) {
            this.titular = titular;
        } else {
            System.out.println("Erro: o nome do titular não pode ser vazio!");
        }
    }

    public void setNumeroConta(int numeroConta) {

        if (numeroConta > 0) {
            this.numeroConta = numeroConta;
        } else {
            System.out.println("Erro: o numero da conta deve ser maior que zero!");
        }
    }

    // 3 - GETTERS

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    // 4 - DEPOSITAR

    public void depositar(double valor) {

        if (valor <= 0 || !Double.isFinite(valor)) {
            System.out.println("[Erro] Valor invalido!");
            return;
        }

        this.saldo += valor;
        System.out.println("Deposito realizado com sucesso!");
    }

    // 5 - SACAR

    public void sacar(double valor) {

        if (valor <= 0 || !Double.isFinite(valor)) {
            System.out.println("[Erro] Valor invalido!");
            return;
        }

        if (valor > this.saldo) {
            System.out.println("[Erro] Saldo insuficiente!");
            return;
        }

        this.saldo -= valor;
        System.out.println("Saque realizado com sucesso!");
    }

    // 6 - EXIBIR DADOS

    public void exibirDados() {

        System.out.printf("""
                Titular: %s
                Numero da conta: %d
                Saldo: R$ %.2f

                """, this.titular, this.numeroConta, this.saldo);
    }

    // 7 - TRANSFERIR

    public void transferir(ContaBancaria destino, double valor) {

        if (destino == null) {
            System.out.println("[Erro] Destino invalido!");
            return;
        }

        if (!isValido(valor)) {
            System.out.println("[Erro] Valor invalido!");
            return;
        }

        if (valor > this.saldo) {
            System.out.println("[Erro] Saldo insuficiente!");
            return;
        }

        this.saldo -= valor;
        destino.saldo += valor;

        System.out.println("Transferencia realizada com sucesso!");
    }

    // VALIDAR VALOR

    public boolean isValido(double valor) {
        return valor > 0 && Double.isFinite(valor);
    }

}