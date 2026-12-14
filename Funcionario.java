public class Funcionario {

    private String nome;
    private String cargo;
    private double salario;
    private String matricula;

    public Funcionario(String nome, String cargo, double salario, String matricula) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public double getSalario() {
        return salario;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public void setCargo(String cargo) {
        if (cargo != null && !cargo.trim().isEmpty()) {
            this.cargo = cargo;
        } else {
            System.out.println("Cargo inválido!");
        }
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            salario += salario * percentual / 100;
        } else {
            System.out.println("Percentual inválido!");
        }
    }

    public double calcularSalarioAnual() {
        return salario * 12;
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$ " + String.format("%.2f", salario));
        System.out.println("Matrícula: " + matricula);
    }
}


