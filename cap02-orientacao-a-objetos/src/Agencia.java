import java.util.Collection;

public class Agencia {
    Collection<? extends Conta> contas;
    // ...

    public Collection<? extends Conta> getContas() {
        return contas;
    }

    public void setContas(Collection<? extends Conta> contas) {
        this.contas = contas;
    }
}
