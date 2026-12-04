public class Praticam {
    private Alunos aluno;
    private Modalidades modalidade;

    public Praticam(Alunos aluno, Modalidades modalidade) {
        this.aluno = aluno;
        this.modalidade = modalidade;
    }

    public Alunos getAluno() {
         return aluno;
    }

    public void setAluno(Alunos aluno) { 
        this.aluno = aluno; 
    }

    public Modalidades getModalidade() { 
        return modalidade; 
    
    }

    public void setModalidade(Modalidades modalidade) {
         this.modalidade = modalidade;
    }

    @Override
    public String toString() {
        return "aluno: " + aluno.getNome() + " modalidade: " + modalidade.getNome();
    }
}