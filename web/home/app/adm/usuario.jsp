<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList" %>
<%@page import="model.Usuario" %>
<%@page import="model.UsuarioDAO" %>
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
        <title>Usuários</title>
    </head>
    <body>
        
        <% 
            ArrayList<Usuario> lista = new UsuarioDAO().getAll();
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Usuários</h1>
        
        <table>
            
            <tr>
                <th>Id</th>
                <th>Nome</th>
                <th>Tipo Usuário Id</th>
                <th>Nascimento</th>
                <th>Logradouro</th>
                <th>Número</th>
                <th>Bairro</th>
                <th>Cidade</th>
                <th>Estado</th>
                <th>UF</th>
                <th>CEP</th>
                
                <th></th>
                <th></th>
            </tr>
            
            <% for( Usuario us : lista ) { %>
                <tr>
                    
                    <td><%= us.getId() %></td>
                    <td><%= esc(us.getNome()) %></td>
                    <td><%= us.getTipoUsuarioId() %></td>
                    
                    <td><%= esc(us.getNascimento()) %></td>
                    <td><%= esc(us.getLogradouro()) %></td>
                    <td><%= esc(us.getNumero()) %></td>
                    <td><%= esc(us.getBairro()) %></td>
                    <td><%= esc(us.getCidade()) %></td>
                    <td><%= esc(us.getEstado()) %></td>
                    <td><%= esc(us.getUf()) %></td>
                    <td><%= esc(us.getCep()) %></td>
                    
                    <td><a href="<%= request.getContextPath() %>/home/app/adm/usuario_form.jsp?id=<%= us.getId() %>">Alterar</a></td>
                    
                    <td><a href="<%= request.getContextPath() %>/home?task=usuario&action=delete&id=<%= us.getId()%>" onclick="return confirm('Deseja realmente excluir Usuário <%= us.getId() %> -- <%= esc(us.getNome()).replace("'", "\\'") %>')" >Excluir</a></td>
                    
                </tr>
            <% } %>
            
        </table>
            
        <button onclick="window.location.href='<%= request.getContextPath() %>/home/app/adm/usuario_form.jsp'">Adicionar</button>
        
    </body>
</html>
