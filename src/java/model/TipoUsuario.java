package model;

public class TipoUsuario {

    private int id;
    private String moduloAdministrativo;
    private String moduloElenco;
    private String moduloFinanceiro;

    public TipoUsuario(int id) {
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

    public String getModuloAdministrativo() {
        return moduloAdministrativo;
    }

    public void setModuloAdministrativo(String moduloAdministrativo) {
        if (moduloAdministrativo == null || !moduloAdministrativo.matches("^[SN]$")) {
            throw new IllegalArgumentException("moduloAdministrativo deve ser 'S' ou 'N'");
        }
        this.moduloAdministrativo = moduloAdministrativo;
    }

    public String getModuloElenco() {
        return moduloElenco;
    }

    public void setModuloElenco(String moduloElenco) {
        if (moduloElenco == null || !moduloElenco.matches("^[SN]$")) {
            throw new IllegalArgumentException("moduloElenco deve ser 'S' ou 'N'");
        }
        this.moduloElenco = moduloElenco;
    }

    public String getModuloFinanceiro() {
        return moduloFinanceiro;
    }

    public void setModuloFinanceiro(String moduloFinanceiro) {
        if (moduloFinanceiro == null || !moduloFinanceiro.matches("^[SN]$")) {
            throw new IllegalArgumentException("moduloFinanceiro deve ser 'S' ou 'N'");
        }
        this.moduloFinanceiro = moduloFinanceiro;
    }

    @Override
    public String toString() {
        return "(" + getId() + ", " + getModuloAdministrativo() + ", " + getModuloElenco() + ", " + getModuloFinanceiro() + ")";
    }
}
