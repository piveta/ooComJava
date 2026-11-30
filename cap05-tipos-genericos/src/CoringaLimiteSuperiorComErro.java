void main(){
    List<? extends Number> l = new ArrayList<Integer>();
    //l.add(1); // Erro de compilação
    //l.add(1.0); // Erro de compilação
    l.add(null);
}