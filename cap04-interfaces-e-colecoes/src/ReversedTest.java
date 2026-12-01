void main(){
    var list = new ArrayList<>();
    list.add("A");
    list.add("B");
    list.add("C");
    list.reversed().add("D");
    list.forEach(System.out::println);
}