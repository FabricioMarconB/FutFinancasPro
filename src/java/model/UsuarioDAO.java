package model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import framework.config.AppConfig;
import framework.dao.DataAccessObject;
import framework.dao.DataBaseConnections;

public class UsuarioDAO extends DataAccessObject<Usuario> {

    @Override
    public void insert(Usuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO usuario (id, nome, senha, tipo_usuario_id, nascimento, logradouro, numero, bairro, cidade, estado, uf, cep) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setString(2, t.getNome());
            preparedStatement.setString(3, t.getSenha());
            preparedStatement.setInt(4, t.getTipoUsuarioId());
            preparedStatement.setString(5, t.getNascimento());
            preparedStatement.setString(6, t.getLogradouro());
            preparedStatement.setString(7, t.getNumero());
            preparedStatement.setString(8, t.getBairro());
            preparedStatement.setString(9, t.getCidade());
            preparedStatement.setString(10, t.getEstado());
            preparedStatement.setString(11, t.getUf());
            preparedStatement.setString(12, t.getCep());

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            preparedStatement.execute();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
    }

    @Override
    public void update(Usuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE usuario SET nome = ?, senha = ?, tipo_usuario_id = ?, nascimento = ?, logradouro = ?, numero = ?, bairro = ?, cidade = ?, estado = ?, uf = ?, cep = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setString(1, t.getNome());
            preparedStatement.setString(2, t.getSenha());
            preparedStatement.setInt(3, t.getTipoUsuarioId());
            preparedStatement.setString(4, t.getNascimento());
            preparedStatement.setString(5, t.getLogradouro());
            preparedStatement.setString(6, t.getNumero());
            preparedStatement.setString(7, t.getBairro());
            preparedStatement.setString(8, t.getCidade());
            preparedStatement.setString(9, t.getEstado());
            preparedStatement.setString(10, t.getUf());
            preparedStatement.setString(11, t.getCep());
            preparedStatement.setInt(12, t.getId());

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            preparedStatement.execute();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
    }

    @Override
    public void delete(Usuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM usuario WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);
            preparedStatement.setInt(1, t.getId());

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            preparedStatement.execute();
        } finally {
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
    }

    @Override
    public Usuario getUnique(Object... values) throws Exception {
        Usuario resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, senha, tipo_usuario_id, nascimento, logradouro, numero, bairro, cidade, estado, uf, cep FROM usuario WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = mapearUsuario(resultSet);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<Usuario> getAll() throws Exception {
        ArrayList<Usuario> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, senha, tipo_usuario_id, nascimento, logradouro, numero, bairro, cidade, estado, uf, cep FROM usuario";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                resultado.add(mapearUsuario(resultSet));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    private Usuario mapearUsuario(ResultSet resultSet) throws Exception {
        Usuario usuario = new Usuario(resultSet.getInt("id"));
        usuario.setNome(resultSet.getString("nome"));
        usuario.setSenhaHash(resultSet.getString("senha"));
        usuario.setTipoUsuarioId(resultSet.getInt("tipo_usuario_id"));

        Date nasc = resultSet.getDate("nascimento");
        if (nasc != null) {
            usuario.setNascimento(nasc.toString());
        }

        usuario.setLogradouro(resultSet.getString("logradouro"));
        usuario.setNumero(resultSet.getString("numero"));
        usuario.setBairro(resultSet.getString("bairro"));
        usuario.setCidade(resultSet.getString("cidade"));
        usuario.setEstado(resultSet.getString("estado"));
        usuario.setUf(resultSet.getString("uf"));
        usuario.setCep(resultSet.getString("cep"));
        return usuario;
    }
}
