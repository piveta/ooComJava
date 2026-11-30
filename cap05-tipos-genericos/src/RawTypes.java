void main(){
//    List<String> nomes = new ArrayList<>();
    List nomes = new ArrayList();
        nomes.add("Maria");
        nomes.add(35); // permitido
    for (int i = 0; i < nomes.size(); i++)
        IO.println(nomes.get(i));

}