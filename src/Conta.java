public abstract class Conta implements IConta  {

    private static final int AGENCIA_PADRAO = 1;
    private static  int SEQUENCIAL = 1;

    protected double saldo;
    protected int agencia;
    protected int numero;


    public Conta() {
       this.agencia = Conta.AGENCIA_PADRAO;
       this.numero = SEQUENCIAL++;
    }

    public void sacar(double valor) {
        saldo -= valor;

    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);

    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void imprimirInfoComuns() {
        System.out.println(String.format("Agência: " +  this.agencia));
        System.out.println(String.format("Conta: " +  this.numero));
        System.out.println(String.format("Saldo: " +  this.saldo));

    }
}

