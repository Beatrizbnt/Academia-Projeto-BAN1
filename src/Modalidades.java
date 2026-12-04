public class Modalidades {
    private int idModalidade;
    private String nome;
    private String descricao;
    private String horario;

    public Modalidades(int idModalidade, String nome, String descricao, String horario) {
        this.idModalidade = idModalidade;
        this.nome = nome;
        this.descricao = descricao;
        this.horario = horario;
    }

    public int getIdModalidade() { 
        return idModalidade; 
    }

    public void setIdModalidade(int idModalidade) {
         this.idModalidade = idModalidade; 
    }

    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) {
         this.nome = nome; 
    }

    public String getDescricao() {
         return descricao; 
    }

    public void setDescricao(String descricao) { 
        this.descricao = descricao; 
    }

    public String getHorario() { 
        return horario;
    }
    public void setHorario(String horario) { this.horario = horario; }

    @Override
    public String toString() {
        return "id: " + idModalidade + " nome: " + nome +
               " descrição: " + descricao + " horário: " + horario;
    }
}