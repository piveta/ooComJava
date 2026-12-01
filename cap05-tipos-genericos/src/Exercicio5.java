class Instrumento { }
class Cordas extends Instrumento { }
class Percussao extends Instrumento { }
class Sopro extends Instrumento { }
class Violao extends Cordas { }
class Bateria extends Percussao { }
class Flauta extends Sopro { }

static void tocar(List<? extends Instrumento> instrumentos) {
    for (Instrumento i : instrumentos)
        IO.println("Tocando " + i.getClass().getSimpleName());
}

void main(){

}
