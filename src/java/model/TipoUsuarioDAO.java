package model;

import framework.config.AppConfig;
import framework.dao.DataAccessObject;
import framework.dao.DataBaseConnections;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class TipoUsuarioDAO extends DataAccessObject<TipoUsuario> {

    @Override
    public void insert(TipoUsuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO tipo_usuario (id, modulo_administrativo, modulo_elenco, modulo_financeiro) VALUES (?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setString(2, t.getModuloAdministrativo());
            preparedStatement.setString(3, t.getModuloElenco());
            preparedStatement.setString(4, t.getModuloFinanceiro());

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
    public void update(TipoUsuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE tipo_usuario SET modulo_administrativo = ?, modulo_elenco = ?, modulo_financeiro = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setString(1, t.getModuloAdministrativo());
            preparedStatement.setString(2, t.getModuloElenco());
            preparedStatement.setString(3, t.getModuloFinanceiro());
            preparedStatement.setInt(4, t.getId());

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
    public void delete(TipoUsuario t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM tipo_usuario WHERE id = ?";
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
    public TipoUsuario getUnique(Object... values) throws Exception {
        TipoUsuario resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, modulo_administrativo, modulo_elenco, modulo_financeiro FROM tipo_usuario WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = new TipoUsuario(resultSet.getInt("id"));
                resultado.setModuloAdministrativo(resultSet.getString("modulo_administrativo"));
                resultado.setModuloElenco(resultSet.getString("modulo_elenco"));
                resultado.setModuloFinanceiro(resultSet.getString("modulo_financeiro"));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<TipoUsuario> getAll() throws Exception {
        ArrayList<TipoUsuario> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, modulo_administrativo, modulo_elenco, modulo_financeiro FROM tipo_usuario";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                TipoUsuario tipoUsuario = new TipoUsuario(resultSet.getInt("id"));
                tipoUsuario.setModuloAdministrativo(resultSet.getString("modulo_administrativo"));
                tipoUsuario.setModuloElenco(resultSet.getString("modulo_elenco"));
                tipoUsuario.setModuloFinanceiro(resultSet.getString("modulo_financeiro"));
                resultado.add(tipoUsuario);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }
}
