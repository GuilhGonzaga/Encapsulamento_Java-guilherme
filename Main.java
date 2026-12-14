
public class Main {
    public static void main(String[] args) {

        Aluno aluno = new Aluno("Guilherme", "2026001", 18, 8.5);

        aluno.setNome("Gonzaga");
        aluno.setIdade(20);
        aluno.setIdade(-5);
        aluno.setNota(9);
        aluno.setNota(15);
        aluno.setNome("");

        System.out.println("\n--- Dados do Aluno ---");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.println("Nota: " + aluno.getNota());
    }
}

