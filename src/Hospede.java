public class Hospede {

    // Atributos privados da classe. Guardam as informações do hóspede.
    private String nome;
    private String email;
    private String cpf;

    // Construtor: usado pra criar um hóspede já passando nome, email e CPF.
    public Hospede(String nome, String email, String cpf) {
        this.nome = nome;   // "this" diferencia o atributo do parâmetro
        this.email = email;
        this.cpf = cpf;
    }

    // Getter: retorna o nome do hóspede.
    public String getNome() {
        return nome;
    }

    // Setter: altera o nome do hóspede.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter: retorna o email do hóspede.
    public String getEmail() {
        return email;
    }

    // Setter: altera o email do hóspede.
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter: retorna o CPF do hóspede.
    public String getCpf() {
        return cpf;
    }

    // Setter: altera o CPF do hóspede.
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    // toString sobrescrito: retorna uma string bonitinha com as infos do hóspede.
    @Override
    public String toString() {
        return "Nome: " + nome + " | Email: " + email + " | CPF: " + cpf;
    }
}
