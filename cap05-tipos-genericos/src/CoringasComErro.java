void main(){

    List<?> l = new ArrayList<String>();
// Erro de compilação:
//    "The method add(capture#2-of ?) in the type
//     List<capture#2-of ?> is not applicable
//     for the arguments (String)"
    //l.add("Maria");

}