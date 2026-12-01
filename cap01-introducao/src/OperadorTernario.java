void main(){
    var idade = Integer.parseInt(IO.readln("Idade: "));
    // O operador ternário tem sintaxe: (expr) ? true : false
    String msg = ((idade >= 18) ? "Maior" : "Menor") + " de 18 anos";
    IO.println(msg);
}