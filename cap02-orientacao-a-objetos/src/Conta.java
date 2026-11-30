import java.math.BigDecimal;

// Exemplo com os getters and setters
public class Conta implements IConta{
    private Double saldo; // era public Double saldo;
    public Double getSaldo(){
        return saldo;
    }
    public void setSaldo(Double saldo){
        this.saldo = saldo;
    }

    @Override
    public void transferirPara(IConta c2, int i) {

    }

    public Conta(Double valor){
        setSaldo(valor);
    }
}

/*
//Exemplo 3 - Capitulo 2
public class Conta{
    public Double saldo;
    public void sacar(Double valor){
        saldo = saldo - valor;
    }
    public void depositar(Double valor){
        saldo = saldo + valor;
    }
}
*/
/* Exemplo 2 - Capitulo 2

import java.math.BigDecimal;

public class Conta{
    public BigDecimal saldo;
    public void sacar(BigDecimal valor){
        saldo = saldo.subtract(valor);
    }
}
*/
/*
Exemplo 1 - Capitulo 2
public class Conta{
    // Corpo da classe
}
*/
