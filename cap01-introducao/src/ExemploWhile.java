void main() {
    int numerador = 1, denominador = 1;
    var soma = 0.0;
    while (numerador <= 100) {
        soma += (double) numerador / denominador;
        numerador += 3;
        denominador++;
    }
    IO.println("Soma: " + soma);
}