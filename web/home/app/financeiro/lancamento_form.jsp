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
            <input type="text" pattern="^(RECEITA|DESPESA|receita|despesa)$" title="Informe RECEITA ou DESPESA" id="tipo" name="tipo" value="<%= lf != null ? lf.getTipo() : "RECEITA" %>" required><br/>
            
            <label for="categoria">Categoria:</label>
            <input type="text" maxlength="50" id="categoria" name="categoria" value="<%= lf != null ? lf.getCategoria() : "" %>" required><br/>
            
            <label for="valor">Valor:</label>
            <input type="number" min="0.01" step="0.01" placeholder="0.00" id="valor" name="valor" value="<%= lf != null ? String.format(Locale.US, "%.2f", lf.getValor()) : "" %>" required><br/>
            
            <label for="data_competencia">Data de Competência:</label>
            <input type="date" id="data_competencia" name="data_competencia" value="<%= ( lf != null && lf.getDataCompetencia() != null ) ? lf.getDataCompetencia() : "" %>" required><br/>
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
