package model;

import framework.util.Hash;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

public class Usuario {

    private int id;
    private String nome;
    private String senha;
    private int tipoUsuarioId;

    private String nascimento;
    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String uf;
    private String cep;

    public Usuario(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("senha não pode ser vazia");
        }
        String aux = Integer.toString(getId()) + senha;
        this.senha = Hash.stringToHash(aux, "SHA-512");
    }

    public void setSenhaHash(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("senha não pode ser vazia");
        }
        this.senha = senha;
    }

    public int getTipoUsuarioId() {
        return tipoUsuarioId;
    }

    public void setTipoUsuarioId(int tipoUsuarioId) {
        if (tipoUsuarioId <= 0) {
            throw new IllegalArgumentException("tipoUsuarioId deve ser maior que zero");
        }
        this.tipoUsuarioId = tipoUsuarioId;
    }

    public String getNascimento() {
        return nascimento;
    }

    public void setNascimento(String nascimento) {
        if (nascimento != null && !nascimento.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            throw new IllegalArgumentException("data de nascimento inválida");
        }
        this.nascimento = nascimento;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        if (uf != null && !uf.matches("^[A-Z]{2}$")) {
            throw new IllegalArgumentException("UF inválida! Informe exatamente 2 letras (Ex: SP)");
        }
        this.uf = uf;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        if (cep != null && !cep.matches("^\\d{5}-\\d{3}$")) {
            throw new IllegalArgumentException("CEP inválido! Formato esperado: 00000-000");
        }
        this.cep = cep;
    }

    @Override
    public String toString() {
        return "(" + getId() + ", " + getNome() + ", " + getSenha() + ")";
    }
}
