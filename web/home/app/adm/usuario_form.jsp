<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="model.Usuario" %>
<%@page import="model.UsuarioDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro Usuário</title>
    </head>
    <body>
        
        <%
            String action = "new";
            Usuario us = null;
            String id = request.getParameter("id");
            if( id != null ) {
                us = new UsuarioDAO().getUnique( Integer.parseInt( id ) );
                if( us != null ) action = "update";
            }
        %>
        
        <%@include file="/home/app/modulos.jsp"%>
        
        <h1>Cadastro Usuário</h1>
        
        <form action="<%= request.getContextPath() %>/home?task=usuario&action=<%= action %>" method="post">
            
            <label for="id">Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe um número inteiro positivo" id="id" name="id" value="<%= us != null ? us.getId() : "" %>" required <%= us != null ? "readonly" : "" %>> <br/>
            
            <label for="nome">Nome:</label>
            <input type="text" maxlength="50" id="nome" name="nome" value="<%= us != null ? us.getNome() : "" %>" required><br/>
            
            <label for="senha">Senha:</label>
            <input type="password" id="senha" name="senha" value="<%= us != null ? us.getSenha() : "" %>" required><br/>
            
            <label for="tipo_usuario_id">Tipo Usuário Id:</label>
            <input type="text" pattern="^[1-9][0-9]*$" title="Informe um número inteiro positivo" id="tipo_usuario_id" name="tipo_usuario_id" value="<%= us != null ? us.getTipoUsuarioId() : "" %>" required> <br/>
            
            <label for="nascimento">Nascimento:</label>
            <input type="date" id="nascimento" name="nascimento" value="<%= ( us != null ) && ( us.getNascimento() != null ) ? us.getNascimento() : "" %>"><br/>
            
            <label for="logradouro">Logradouro:</label>
            <input type="text" maxlength="100" id="logradouro" name="logradouro" value="<%= ( us != null ) && ( us.getLogradouro() != null ) ? us.getLogradouro() : "" %>"><br/>
            
            <label for="numero">Número:</label>
            <input type="text" maxlength="10" id="numero" name="numero" value="<%= ( us != null ) && ( us.getNumero() != null ) ? us.getNumero() : "" %>"><br/>
            
            <label for="bairro">Bairro:</label>
            <input type="text" maxlength="100" id="bairro" name="bairro" value="<%= ( us != null ) && ( us.getBairro() != null ) ? us.getBairro() : "" %>"><br/>
            
            <label for="cidade">Cidade:</label>
            <input type="text" maxlength="100" id="cidade" name="cidade" value="<%= ( us != null ) && ( us.getCidade() != null ) ? us.getCidade() : "" %>"><br/>
            
            <label for="estado">Estado:</label>
            <input type="text" maxlength="50" id="estado" name="estado" value="<%= ( us != null ) && ( us.getEstado() != null ) ? us.getEstado() : "" %>"><br/>
            
            <label for="uf">UF :</label>
            <input type="text" pattern="^[A-Za-z]{2}$" maxlength="2" title="Sigla da UF com 2 letras (Ex: SP)" id="uf" name="uf" value="<%= ( us != null ) && ( us.getUf() != null ) ? us.getUf() : "" %>"><br/>
            
            <label for="cep">CEP (00000-000):</label>
            <input type="text" pattern="^\d{5}-\d{3}$" maxlength="9" placeholder="00000-000" title="Formato: 00000-000" id="cep" name="cep" value="<%= ( us != null ) && ( us.getCep() != null ) ? us.getCep() : "" %>">
            <input type="button" value="Buscar Endereço" name="buscar_endereco" onclick="buscar_endereco_cep()" />
            <br/>
            
            <input type="submit" value="Salvar">
            
        </form>
            
        <script>
            function buscar_endereco_cep() {
                const xhr = new XMLHttpRequest();
                const regexCEP = /^\d{5}-\d{3}$/;
                var cep = document.getElementById("cep").value.trim();
                
                if( cep !== "" ) {                    
                    if( regexCEP.test(cep) === true ) {
                        var url = "https://viacep.com.br/ws/" + cep.replace('-', '') + "/json/";
                        xhr.onreadystatechange = function() {
                            if ( xhr.readyState === 4 && xhr.status === 200 ) {
                                var endereco_json = JSON.parse(xhr.responseText);
                                if ( endereco_json.erro ) {
                                    alert("CEP não encontrado na base dos Correios!");
                                    return;
                                }
                                document.getElementById("logradouro").value = endereco_json["logradouro"] || "";
                                document.getElementById("bairro").value = endereco_json["bairro"] || "";
                                document.getElementById("cidade").value = endereco_json["localidade"] || "";
                                document.getElementById("uf").value = endereco_json["uf"] || "";
                                document.getElementById("estado").value = endereco_json["estado"] || "";
                            }
                        };
                        xhr.open( "GET", url );
                        xhr.send();
                    } else {
                        alert("CEP deve estar no formato 00000-000");
                        document.getElementById("cep").value = "";
                    }                    
                }
            }
        </script>
        
    </body>
</html>
