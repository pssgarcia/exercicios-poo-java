package ContaBancaria;
public class ContaBancaria {
    private int numero;
    private String cpf;
    private double saldo;
    private double limite;

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(12345, "123.456.789-00", 1000.0);
        
        System.out.println("Conta criada: " + conta);
        
        conta.depositar(500.0);
        System.out.println("Após depósito de R$500: " + conta);
        
        conta.sacar(200.0);
        System.out.println("Após saque de R$200: " + conta);
        
        conta.sacar(1500.0);
        System.out.println("Após saque de R$1500: " + conta);
        
        conta.depositar(100.0);
        System.out.println("Após depósito de R$100: " + conta);
    }

    public ContaBancaria(int numero, String cpf, double limite) {
        this.numero = numero;
        this.cpf = cpf;
        this.limite = limite;
        this.saldo = 0.0;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) return false;
        if (saldo + limite >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void depositar(double valor) {
        if (valor <= 0) return;
        if (saldo < 0) {
            double taxa = Math.abs(saldo) * 0.03;
            double valorComTaxa = valor - taxa;
            saldo += valorComTaxa;
        } else {
            saldo += valor;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return "Conta: " + numero + ", CPF: " + cpf + ", Saldo: R$" + String.format("%.2f", saldo) + ", Limite: R$" + String.format("%.2f", limite);
    }
}
