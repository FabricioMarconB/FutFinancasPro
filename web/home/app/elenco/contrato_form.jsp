<%@page import="java.util.Locale"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Contrato" %>
<%@page import="model.ContratoDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Contrato</title>
    </head>
    <body>
        
        <%
            String action = "new";
            Contrato ct = null;
            String id = request.getParameter("id");
            if( id != null ) {
                ct = new ContratoDAO().getUnique( Integer.parseInt( id ) );
                if( ct != null ) action = "update";
            }
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro Contrato</h1>
        
        <form action="<%= request.getContextPath() %>/home?task=contrato&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe um número inteiro positivo" id="id" name="id" value="<%= ct != null ? ct.getId() : "" %>" required <%= ct != null ? "readonly" : "" %>> <br/>
            
            <label for="clube_id">Clube Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe o Id numérico do clube" id="clube_id" name="clube_id" value="<%= ct != null ? ct.getClubeId() : "" %>" required><br/>
            
            <label for="atleta_id">Atleta Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe o Id numérico do atleta" id="atleta_id" name="atleta_id" value="<%= ct != null ? ct.getAtletaId() : "" %>" required><br/>
            
            <label for="salario">Salário Mensal:</label>
            <input type="number" min="0.01" step="0.01" placeholder="0.00" id="salario" name="salario" value="<%= ct != null ? String.format(Locale.US, "%.2f", ct.getSalario()) : "" %>" required><br/>
            
            <label for="multa_rescisoria">Multa Rescisória:</label>
            <input type="number" min="0.00" step="0.01" placeholder="0.00" id="multa_rescisoria" name="multa_rescisoria" value="<%= ct != null ? String.format(Locale.US, "%.2f", ct.getMultaRescisoria()) : "" %>" required><br/>
            
            <label for="data_inicio">Data de Início:</label>
            <input type="date" id="data_inicio" name="data_inicio" value="<%= ( ct != null && ct.getDataInicio() != null ) ? ct.getDataInicio() : "" %>" required><br/>
            
            <label for="data_fim">Data de Fim:</label>
            <input type="date" id="data_fim" name="data_fim" value="<%= ( ct != null && ct.getDataFim() != null ) ? ct.getDataFim() : "" %>" required><br/>
            
           <label for="status">Status Contratual:</label>
           <select id="status" name="status" class="input-padrao" required>
                <option value="ATIVO" <%= (ct == null || "ATIVO".equals(ct.getStatus())) ? "selected" : "" %>>Ativo</option>
                <option value="ENCERRADO" <%= (ct != null && "ENCERRADO".equals(ct.getStatus())) ? "selected" : "" %>>Encerrado</option>
                <option value="RESCINDIDO" <%= (ct != null && "RESCINDIDO".equals(ct.getStatus())) ? "selected" : "" %>>Rescindido</option>
                <option value="SUSPENSO" <%= (ct != null && "SUSPENSO".equals(ct.getStatus())) ? "selected" : "" %>>Suspenso</option>
           </select><br/>
            
            <input type="submit" value="Salvar">
            
        </form>
        
    </body>
</html>
