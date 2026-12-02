package model;

public class Atleta {

    private int id;
    private String nome;
    private String cpf;
    private String dataNascimento;
    private String posicao;
    private int numeroCamisa;

    public Atleta(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("id deve ser maior que zero");
        }
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome não pode ser vazio");
        }
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf == null || !cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$")) {
            throw new IllegalArgumentException("CPF inválido. Formato esperado: 000.000.000-00");
        }
        this.cpf = cpf;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        if (dataNascimento == null || !dataNascimento.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            throw new IllegalArgumentException("data de nascimento inválida");
        }
        this.dataNascimento = dataNascimento;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        if (posicao == null || posicao.isBlank()) {
            throw new IllegalArgumentException("posição não pode ser vazia");
        }
        this.posicao = posicao;
    }

    public int getNumeroCamisa() {
        return numeroCamisa;
    }

    public void setNumeroCamisa(int numeroCamisa) {
        if (numeroCamisa < 1 || numeroCamisa > 99) {
            throw new IllegalArgumentException("número da camisa deve estar entre 1 e 99");
        }
        this.numeroCamisa = numeroCamisa;
    }

    @Override
    public String toString() {
        return "(" + getId() + ", " + getNome() + ", " + getPosicao() + ")";
    }
}
