public class Aluno {

    private String nome;
    private String matricula;
    private int idade;
    private double nota;

    public Aluno(String nome, String matricula, int idade, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        setNome(nome);
        setIdade(idade);
        setNota(nota);
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdade() {
        return idade;
    }

    public double getNota() {
        return nota;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("Nome inválido!");
        }
    }

    public void setIdade(int idade) {
        if (idade > 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida!");
        }
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {
            this.nota = nota;
        } else {
            System.out.println("Nota inválida!");
        }
    }
}


