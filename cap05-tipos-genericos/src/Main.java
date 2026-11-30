void main(){
    var a = new Adaptador<String>("Teste");
    IO.println(a.obter());
    a.escrever("Novo Valor");
    IO.println(a.obter());
}