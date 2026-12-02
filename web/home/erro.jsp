<%@page import="framework.log.ExceptionLogTrack"%>
<%@page contentType="text/html" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Aviso</title>
        <link rel="stylesheet" href="<%= request.getContextPath() %>/css/estilo.css">
    </head>
    <body>
        <%
            Integer statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
            Throwable causa = exception;
            if (causa instanceof jakarta.servlet.ServletException && causa.getCause() != null) {
                causa = causa.getCause();
            }

            if ((causa instanceof Exception) && (request.getAttribute("erro_registrado") == null)) {
                ExceptionLogTrack.getInstance().addLog((Exception) causa);
            }

            String mensagem;
            if (causa != null && causa.getMessage() != null && !causa.getMessage().isBlank()) {
                mensagem = causa.getMessage();
            } else if (statusCode != null && statusCode == 403) {
                mensagem = "Perfil sem permisão para acesso.";
            } else if (statusCode != null && statusCode == 404) {
                mensagem = "Página não encontrada(404).";
            } else {
                mensagem = "Erro.";
            }

            boolean autenticado = (session != null) && (session.getAttribute("usuario_sessao") != null);
        %>
        <h1>Aviso</h1>
        <p>Não foi possível concluir a operação solicitada.</p>
        <p><strong>Mensagem:</strong> <%= mensagem.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;") %></p>
        <% if (causa != null) { %>
            <p><small>Registro gravado.</small></p>
        <% } %>
        <% if (autenticado) { %>
            <button onclick="window.location.href='<%= request.getContextPath() %>/home/app/menu.jsp'">Voltar ao Menu</button>
        <% } else { %>
            <button onclick="window.location.href='<%= request.getContextPath() %>/home/login.jsp'">Ir para o Login</button>
        <% } %>
    </body>
</html>
