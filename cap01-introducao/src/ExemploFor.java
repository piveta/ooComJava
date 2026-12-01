void main(){
    double soma = 0.0;
    for(int numerador = 1, denominador = 1; numerador <= 100;
        numerador += 3, denominador++)
        soma += (double) numerador / denominador;
    IO.println("Soma: " + soma);
    System.out.println(Locale.getDefault());

    IO.println("Soma: " + String.format(Locale.US,"%.2f", soma));

}
