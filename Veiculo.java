

public class Veiculo {

    private String modelo;
    private String placa;
    private double valorDiaria;
    private boolean disponivel;

    public Veiculo(String modelo, String placa, double valorDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.disponivel = true;
        setValorDiaria(valorDiaria);
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria > 0) {
            this.valorDiaria = valorDiaria;
        } else {
            System.out.println("Valor da diária inválido!");
        }
    }

    public void alugar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Veículo alugado com sucesso!");
        } else {
            System.out.println("Veículo já está alugado!");
        }
    }

    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Veículo devolvido com sucesso!");
        } else {
            System.out.println("Veículo já está disponível!");
        }
    }

    public double calcularLocacao(int dias) {
        if (dias > 0) {
            return valorDiaria * dias;
        } else {
            System.out.println("Quantidade de dias inválida!");
            return 0;
        }
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Placa: " + placa);
        System.out.println("Valor da diária: R$ " +
            String.format("%.2f", valorDiaria));
        System.out.println("Disponível: " +
            (disponivel ? "Sim" : "Não"));
    }
}

