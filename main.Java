
public class Main {
    public static void main(String[] args) {

        Veiculo veiculo = new Veiculo("Fiat Uno", "ABC1D23", 120.0);

        veiculo.alugar();
        veiculo.alugar();

        System.out.println("Valor da locação de 5 dias: R$ " +
            String.format("%.2f", veiculo.calcularLocacao(5)));

        veiculo.devolver();
        veiculo.devolver();

        veiculo.setValorDiaria(-50);
        veiculo.setValorDiaria(150);

        System.out.println("\n--- Dados do Veículo ---");
        veiculo.exibirInformacoes();
    }
}
