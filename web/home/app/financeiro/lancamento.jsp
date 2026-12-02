<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.LancamentoFinanceiro" %>
<%@page import="model.LancamentoFinanceiroDAO" %>
<%!
    private String esc(String s) {
        if (s == null) return "-";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lançamentos Financeiros</title>
    </head>
    <body>
        
        <% 
            ArrayList<LancamentoFinanceiro> lista = new LancamentoFinanceiroDAO().getAll();
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Lançamentos Financeiros</h1>
        
        <table>
            <tr>
                <th>Id</th>
                <th>Clube Id</th>
                <th>Descrição</th>
                <th>Tipo</th>
                <th>Categoria</th>
                <th>Valor (R$)</th>
                <th>Data Competência</th>
                <th></th>
                <th></th>
            </tr>
            
            <% for( LancamentoFinanceiro lf : lista ) { %>
                <tr>
                    <td><%= lf.getId() %></td>
                    <td><%= lf.getClubeId() %></td>
                    <td><%= esc(lf.getDescricao()) %></td>
                    <td><%= esc(lf.getTipo()) %></td>
                    <td><%= esc(lf.getCategoria()) %></td>
                    <td><%= String.format("%,.2f", lf.getValor()) %></td>
                    <td><%= esc(lf.getDataCompetencia()) %></td>
                    
                    <td><a href="<%= request.getContextPath() %>/home/app/financeiro/lancamento_form.jsp?id=<%= lf.getId() %>">Alterar</a></td>
                    <td><a href="<%= request.getContextPath() %>/home?task=lancamento&action=delete&id=<%= lf.getId() %>" onclick="return confirm('Deseja realmente excluir Lançamento <%= lf.getId() %> -- <%= esc(lf.getDescricao()).replace("'", "\\'") %>')">Excluir</a></td>
                </tr>
            <% } %>
        </table>
            
        <button onclick="window.location.href='<%= request.getContextPath() %>/home/app/financeiro/lancamento_form.jsp'">Adicionar</button>
        
    </body>
</html>
