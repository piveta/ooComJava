class Veiculo {
    public void mover() {
        IO.println("Veículo em movimento");
    }
}

class Carro extends Veiculo {
    public void buzinar() {
        IO.println("Buzina acionada");
    }
}

class Moto extends Veiculo {
    public void empinar() {
        IO.println("Moto empinando");
    }
}

public void adicionar(List<? super Carro> lista) {
    lista.add(new Carro());// permitido
}
public static void imprimir(List<? extends Veiculo> lista) {
    for (Veiculo v : lista)
        v.mover(); // ok
    // lista.add(new Carro()); // Não permitido!
}

void main() {
    List<Carro> carros = new ArrayList<>();
    carros.add(new Carro());
    // ERRO: List<Carro> não é um subtipo de List<Veiculo>
  //  List<Veiculo> veiculos = carros; // Erro de compilação!
/*
    veiculos.add(new Moto()); // Se compilasse, isso seria possível...
    // Mas geraria erros em tempo de execução
    Carro c = carros.get(0);
    // Gera uma ClassCastException
*/
}
