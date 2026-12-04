public class PersonalTrainers {
    private Long cpf;
    private String nome;
    private String especialidade;
    
    public PersonalTrainers(Long cpf, String nome, String especialidade) {
        this.cpf = cpf;
        this.nome = nome;
        this.especialidade = especialidade;
    }
    

    public Long getCpf() {
        return cpf;
    }

    public void setCpf(Long cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

     public String toString() {
        return "cpf: " + cpf + " nome: " + nome + " especialidade: " + especialidade;
    }
}

