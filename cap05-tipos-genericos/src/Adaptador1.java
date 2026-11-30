public class Adaptador1{
    Object objeto;
    public Object obter(){
        return objeto;
    }
    public void escrever(Object o){
        objeto = o;
    }
    public Adaptador1(Object inicial){
        objeto = inicial;
    }
}
void main(){
    Adaptador1 a = new Adaptador1("Teste");
    IO.println(a.obter());
    a.escrever("Novo Valor");
    IO.println(a.obter());
}