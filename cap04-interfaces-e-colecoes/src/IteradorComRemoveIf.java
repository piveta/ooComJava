void main(){
    var nomes = new ArrayList<String>();
    nomes.add("Jorge");
    nomes.add("Maria");
    nomes.add("Pedro");
    nomes.add("Paulo");
    nomes.removeIf(nome -> nome.startsWith("P"));
}
