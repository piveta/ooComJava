void main(){
    List<? super Number> l = new ArrayList<Number>();
    l.add(10); // permitido
    l.add(1.0); // permitido
//    l.add(new Object()); // erro de compilação
}