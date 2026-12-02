package model;

public class Contrato {

    private int id;
    private int clubeId;
    private int atletaId;
    private double salario;
    private double multaRescisoria;
    private String dataInicio;
    private String dataFim;
    private String status;

    public Contrato(int id) {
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

    public int getAtletaId() {
        return atletaId;
    }

    public void setAtletaId(int atletaId) {
        if (atletaId <= 0) {
            throw new IllegalArgumentException("atletaId deve ser maior que zero");
        }
        this.atletaId = atletaId;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("salário mensal deve ser maior que zero");
        }
        this.salario = salario;
    }

    public double getMultaRescisoria() {
        return multaRescisoria;
    }

    public void setMultaRescisoria(double multaRescisoria) {
        if (multaRescisoria < 0) {
            throw new IllegalArgumentException("multa rescisória não pode ser negativa");
        }
        this.multaRescisoria = multaRescisoria;
    }

    public String getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(String dataInicio) {
        if (dataInicio == null || !dataInicio.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            throw new IllegalArgumentException("data de início inválida");
        }
        if (this.dataFim != null && dataInicio.compareTo(this.dataFim) > 0) {
            throw new IllegalArgumentException("data de início não pode ser < data de fim");
        }
        this.dataInicio = dataInicio;
    }

    public String getDataFim() {
        return dataFim;
    }

    public void setDataFim(String dataFim) {
        if (dataFim == null || !dataFim.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            throw new IllegalArgumentException("data de fim inválida");
        }
        if (this.dataInicio != null && dataFim.compareTo(this.dataInicio) < 0) {
            throw new IllegalArgumentException("data de fim não pode ser >  data de início");
        }
        this.dataFim = dataFim;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || !status.matches("^(ATIVO|ENCERRADO|RESCINDIDO|SUSPENSO)$")) {
            throw new IllegalArgumentException("status contratual inválido! Use: ATIVO, ENCERRADO, RESCINDIDO ou SUSPENSO");
        }
        this.status = status;
    }
}
