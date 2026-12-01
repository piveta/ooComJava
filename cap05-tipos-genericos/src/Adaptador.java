public class Adaptador<T>{
    T objeto;
    public T obter(){
        return objeto;
    }
    public void escrever(T o){
        objeto = o;
    }
    public Adaptador(T inicial){
        objeto = inicial;
    }
}
