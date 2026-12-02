package model;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.format.DateTimeFormatter;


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

        try {
            LocalDate data = LocalDate.parse(dataNascimento);
            LocalDate hoje = LocalDate.now();

            if (data.isAfter(hoje)) {
                throw new IllegalArgumentException("A data de nascimento não pode ser no futuro.");
            }
            
            if (data.getYear() < 1950) {
                throw new IllegalArgumentException("Ano de nascimento muito antigo.");
            }

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data de nascimento inválida.");
        }

        this.dataNascimento = dataNascimento;
    }
    
    public String getDataNascimentoFormatada() {
        if (this.dataNascimento == null || this.dataNascimento.isBlank()) {
            return "";
        }
        
        String[] partes = this.dataNascimento.split("-");
        return partes[2] + "/" + partes[1] + "/" + partes[0];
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
        if (numeroCamisa < 0 || numeroCamisa > 999) {
            throw new IllegalArgumentException("número da camisa deve estar entre 0 e 999");
        }
        this.numeroCamisa = numeroCamisa;
    }

    @Override
    public String toString() {
        return "(" + getId() + ", " + getNome() + ", " + getPosicao() + ")";
    }
}
