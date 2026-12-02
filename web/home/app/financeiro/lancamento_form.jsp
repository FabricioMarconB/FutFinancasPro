<%@page import="java.util.Locale"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.LancamentoFinanceiro" %>
<%@page import="model.LancamentoFinanceiroDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Lançamento Financeiro</title>
    </head>
    <body>
        
        <%
            String action = "new";
            LancamentoFinanceiro lf = null;
            String id = request.getParameter("id");
            if( id != null ) {
                lf = new LancamentoFinanceiroDAO().getUnique( Integer.parseInt( id ) );
                if( lf != null ) action = "update";
            }
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro Lançamento Financeiro</h1>
        
        <form action="<%= request.getContextPath() %>/home?task=lancamento&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe um número inteiro positivo" id="id" name="id" value="<%= lf != null ? lf.getId() : "" %>" required <%= lf != null ? "readonly" : "" %>> <br/>
            
            <label for="clube_id">Clube Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe o Id do clube" id="clube_id" name="clube_id" value="<%= lf != null ? lf.getClubeId() : "" %>" required><br/>
            
            <label for="descricao">Descrição:</label>
            <input type="text" maxlength="200" id="descricao" name="descricao" value="<%= lf != null ? lf.getDescricao() : "" %>" required><br/>
            
            <label for="tipo">Tipo:</label>
            <select id="tipo" name="tipo" class="input-padrao" required>
                <option value="RECEITA" <%= (lf == null || "RECEITA".equals(lf.getTipo())) ? "selected" : "" %>>Receita</option>
                <option value="DESPESA" <%= (lf != null && "DESPESA".equals(lf.getTipo())) ? "selected" : "" %>>Despesa</option>
            </select><br/>
            
            <label for="categoria">Categoria:</label>
            <select id="categoria" name="categoria" class="input-padrao" required>
                <option value="Bilheteria" <%= (lf != null && "Bilheteria".equals(lf.getCategoria())) ? "selected" : "" %>>Bilheteria</option>
                <option value="Sócio Torcedor" <%= (lf != null && "Sócio Torcedor".equals(lf.getCategoria())) ? "selected" : "" %>>Sócio Torcedor</option>
                <option value="Direitos de Transmissão" <%= (lf != null && "Direitos de Transmissão".equals(lf.getCategoria())) ? "selected" : "" %>>Direitos de Transmissão</option>
                <option value="Patrocínio" <%= (lf != null && "Patrocínio".equals(lf.getCategoria())) ? "selected" : "" %>>Patrocínio</option>
                <option value="Venda de Atleta" <%= (lf != null && "Venda de Atleta".equals(lf.getCategoria())) ? "selected" : "" %>>Venda de Atleta</option>
                <option value="Premiação" <%= (lf != null && "Premiação".equals(lf.getCategoria())) ? "selected" : "" %>>Premiação</option>
                <option value="Folha Salarial" <%= (lf != null && "Folha Salarial".equals(lf.getCategoria())) ? "selected" : "" %>>Folha Salarial</option>
                <option value="Compra de Atleta" <%= (lf != null && "Compra de Atleta".equals(lf.getCategoria())) ? "selected" : "" %>>Compra de Atleta</option>
                <option value="Multa Rescisória" <%= (lf != null && "Multa Rescisória".equals(lf.getCategoria())) ? "selected" : "" %>>Multa Rescisória</option>
                <option value="Logística e Viagens" <%= (lf != null && "Logística e Viagens".equals(lf.getCategoria())) ? "selected" : "" %>>Logística e Viagens</option>
                <option value="Manutenção e Operação" <%= (lf != null && "Manutenção e Operação".equals(lf.getCategoria())) ? "selected" : "" %>>Manutenção e Operação</option>
                <option value="Impostos e Taxas" <%= (lf != null && "Impostos e Taxas".equals(lf.getCategoria())) ? "selected" : "" %>>Impostos e Taxas</option>
                <option value="Outros" <%= (lf != null && "Outros".equals(lf.getCategoria())) ? "selected" : "" %>>Outros</option>
            </select><br/>
            
            <label for="valor">Valor:</label>
            <input type="number" min="0.01" step="0.01" placeholder="0.00" id="valor" name="valor" value="<%= lf != null ? String.format(Locale.US, "%.2f", lf.getValor()) : "" %>" required><br/>
            
            <label for="data_competencia">Data de Competência:</label>
            <input type="date" id="data_competencia" name="data_competencia" value="<%= ( lf != null && lf.getDataCompetencia() != null ) ? lf.getDataCompetencia() : "" %>" required><br/>
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
