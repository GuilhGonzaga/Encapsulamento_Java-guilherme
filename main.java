public class main {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
            "Mariana", "Desenvolvedora", 3000.0, "F001"
        );

        funcionario.aumentarSalario(10);
        funcionario.aumentarSalario(-20);

        funcionario.setCargo("Analista");
        funcionario.setCargo("");

        System.out.println("\n--- Dados do Funcionário ---");
        funcionario.exibirInformacoes();

        System.out.println("Salário anual: R$ " +
            String.format("%.2f", funcionario.calcularSalarioAnual()));
    }
}

