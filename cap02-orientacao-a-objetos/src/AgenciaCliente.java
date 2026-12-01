void main(){

    // Lista baseada em um vetor de contas correntes
    Agencia a1 = new Agencia();
    a1.setContas(new ArrayList<ContaCorrente>());
    //a1.getContas().add(new  ContaCorrente(100.00));
// Lista encadeada de poupanças
    Agencia a2 = new Agencia();
    a2.setContas(new LinkedList<Conta>());

}
