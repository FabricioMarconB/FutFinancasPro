package model;

public class LancamentoFinanceiro {

    private int id;
    private int clubeId;
    private String descricao;
    private String tipo;
    private String categoria;
    private double valor;
    private String dataCompetencia;

    public LancamentoFinanceiro(int id) {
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

    public int getClubeId() {
        return clubeId;
    }

    public void setClubeId(int clubeId) {
        if (clubeId <= 0) {
            throw new IllegalArgumentException("clubeId deve ser maior que zero");
        }
        this.clubeId = clubeId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("descrição não pode ser vazia");
        }
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || !tipo.matches("^(RECEITA|DESPESA)$")) {
            throw new IllegalArgumentException("tipo inválido! Use RECEITA ou DESPESA");
        }
        this.tipo = tipo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("categoria não pode ser vazia");
        }
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("valor do lançamento deve ser maior que zero");
        }
        this.valor = valor;
    }

    public String getDataCompetencia() {
        return dataCompetencia;
    }

    public void setDataCompetencia(String dataCompetencia) {
        if (dataCompetencia == null || !dataCompetencia.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            throw new IllegalArgumentException("data de competência inválida");
        }
        this.dataCompetencia = dataCompetencia;
    }
}
