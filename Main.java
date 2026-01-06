public class Main {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Robson", "111", 7, 9);
        Aluno aluno2 = new Aluno("Nelson", "222", 2, 9);
        Aluno aluno3 = new Aluno("Limão", "333", 7, 9);

        Turma turma1 = new Turma();
        turma1.adicionarAluno(aluno1);
        turma1.adicionarAluno(aluno2);
        turma1.adicionarAluno(aluno3);

        turma1.listaAluno();
        System.out.println("--------------------------------------");
        turma1.buscarPorMatricola("222");
    }
}