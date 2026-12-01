void main() {
    int numerador = 1, denominador = 1;
    var soma = 0.0;
    do {
        soma += (double) numerador / denominador;
        numerador += 3;
        denominador++;
    } while (numerador <= 100);
    IO.println("Soma: " + soma);
}