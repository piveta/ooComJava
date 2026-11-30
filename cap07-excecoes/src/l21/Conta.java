package l21;

import l20.LimiteUnitarioExcedidoException;

import java.math.BigDecimal;

public class Conta {
    private BigDecimal limiteUnitario;
    private BigDecimal saldo;
    public Conta(BigDecimal saldo, BigDecimal limiteUnitario) {
        this.saldo = saldo;
        this.limiteUnitario = limiteUnitario;
    }
    public void sacar(BigDecimal valor)
            throws LimiteUnitarioExcedidoException {
        if (valor.compareTo(limiteUnitario) > 0)
            throw new LimiteUnitarioExcedidoException
                    ("Limite unitário de saque excedido: " + valor);
        saldo = saldo.subtract(valor);
    }

    public static void main() {
        Conta c = new Conta(new BigDecimal(10000), new BigDecimal(1000));
        try {
            c.sacar(new BigDecimal(1500));
        } catch (LimiteUnitarioExcedidoException e) {
            IO.println("Limite Excedido!");
        }
    }
}
