package l4;


    public class Conta{
        public Double saldo;// (*@ \label{oo:l2:saldo} @*)
        public void sacar(Double valor){// (*@ \label{oo:l2:sacarInicio} @*)
            saldo = saldo - valor; // ou saldo -= valor;
        } //(*@ \label{oo:l2:sacarFim} @*)

        public void depositar(Double valor){
            saldo = saldo + valor; // ou saldo += valor;
        }
    }

