public class Aluno {

    private String nome;
    private String matricola;
    private double nota1;
    private double nota2;

    public Aluno(String nome, String matricola, double nota1, double nota2){
        this.nome = nome;
        this.matricola = matricola;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia(double nota1, double nota2){
        double media = (nota1 + nota2) / 2;
        return media;
    }

    public String situacao(double media){
        if (media >= 7) {
            return "Aprovado!";

        } else{
            return "REPROVADO!!!";
        }
    }

    public void exibirInfor(){
        System.out.println("Nome: " + nome + " Matrícola: " + matricola +
        " Notas: " + nota1 + " e " + nota2 + " Média: " + calcularMedia(nota1, nota2 )+ 
        "   Situação: " + situacao(calcularMedia(nota1, nota2)));
    }

    public String getMatricola(){
        return matricola;
    }
}