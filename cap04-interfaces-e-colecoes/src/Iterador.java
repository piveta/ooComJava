void main(){
    var nomes = new ArrayList<String>();
    nomes.add("Jorge");
    nomes.add("Maria");
    nomes.add("Pedro");
    nomes.add("Paulo");

    var iterador = nomes.iterator();
    while (iterador.hasNext()) {
        var nome = iterador.next();
        if (nome.startsWith("P"))
            iterador.remove();
    }
}
