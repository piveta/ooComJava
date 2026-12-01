public class ContaCorrente extends Conta implements IConta{
    private Double limiteDiarioSaque;
    public Double getLimiteDiarioSaque(){
        return limiteDiarioSaque;
    }
    public void setLimiteDiarioSaque(Double limiteDiarioSaque){
        this.limiteDiarioSaque = limiteDiarioSaque;
    }
    public ContaCorrente(Double valor) {
        super(valor);
    }
        public void sacar(Double valor){
            super.sacar(valor);
            descontarTarifa(valor);
        }

        public void transferir(Conta destino, Double valor) {

    }

    private void descontarTarifa(Double valor) {
        setSaldo(getSaldo() - valor * 0.01);
    }
    // Outros construtores, atributos e métodos.

}
