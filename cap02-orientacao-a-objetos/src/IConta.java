public interface IConta{
    public Double getSaldo();
    public void setSaldo(Double saldo);
    public default void sacar(Double valor){
        setSaldo(getSaldo() - valor); // era saldo = saldo - valor;
    }
    public default void transferir(IConta destino, Double valor) {
        destino.depositar(valor);
        this.sacar(valor);
    }
    public default void depositar(Double valor){
        setSaldo(getSaldo() + valor); // era saldo = saldo + valor;
    }

    void transferirPara(IConta c2, int i);
}
