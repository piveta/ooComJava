void main() {
    Map<String, String> carros = new HashMap<>();
    carros.put("ABCD2935", "Tesla Model S");
    carros.put("YJKF9353", "Toyota Corolla");
    carros.put("WFLO1304", "Honda CRV");
    var key = "ABCD2935";
    if (carros.containsKey(key)){
        IO.println("Dados do veículo:");
        IO.println(carros.get(key));
        IO.println("Removendo o veículo...");
        carros.remove(key);
    } else
        IO.println("Veículo não encontrado!");
}