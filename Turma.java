

public class Turma {
    private Aluno[] alunos = new Aluno[5];
    private int quantidade = 0;

    public void adicionarAluno (Aluno aluno){
        if (quantidade < alunos.length) {
            alunos[quantidade] = aluno;
            quantidade++;
        } else {
            System.out.println("Não foi possível adicionar: turma cheia.");
        }
    }

    public void listaAluno(){
        for (int i = 0; i < alunos.length; i++){
            Aluno a = alunos[i];

            if (a != null) {
                a.exibirInfor();
            }
            
        }
    }

    public Aluno buscarPorMatricola(String matricola){
        for (int i = 0; i < quantidade; i++){
            Aluno a = alunos[i];
            if (a != null  && a.getMatricola().equals()){
                a.exibirInfor();
            }
        }
        return null;
    }
    
}
