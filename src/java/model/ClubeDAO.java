package model;

import framework.config.AppConfig;
import framework.dao.DataAccessObject;
import framework.dao.DataBaseConnections;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class ClubeDAO extends DataAccessObject<Clube> {

    @Override
    public void insert(Clube t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO clube (id, nome, sigla, cnpj, estadio, orcamento) VALUES (?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setString(2, t.getNome());
            preparedStatement.setString(3, t.getSigla());
            preparedStatement.setString(4, t.getCnpj());
            preparedStatement.setString(5, t.getEstadio());
            preparedStatement.setDouble(6, t.getOrcamento());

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
    public void update(Clube t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE clube SET nome = ?, sigla = ?, cnpj = ?, estadio = ?, orcamento = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setString(1, t.getNome());
            preparedStatement.setString(2, t.getSigla());
            preparedStatement.setString(3, t.getCnpj());
            preparedStatement.setString(4, t.getEstadio());
            preparedStatement.setDouble(5, t.getOrcamento());
            preparedStatement.setInt(6, t.getId());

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
    public void delete(Clube t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM clube WHERE id = ?";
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
    public Clube getUnique(Object... values) throws Exception {
        Clube resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, sigla, cnpj, estadio, orcamento FROM clube WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = new Clube(resultSet.getInt("id"));
                resultado.setNome(resultSet.getString("nome"));
                resultado.setSigla(resultSet.getString("sigla"));
                resultado.setCnpj(resultSet.getString("cnpj"));
                resultado.setEstadio(resultSet.getString("estadio"));
                resultado.setOrcamento(resultSet.getDouble("orcamento"));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<Clube> getAll() throws Exception {
        ArrayList<Clube> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, sigla, cnpj, estadio, orcamento FROM clube";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                Clube clube = new Clube(resultSet.getInt("id"));
                clube.setNome(resultSet.getString("nome"));
                clube.setSigla(resultSet.getString("sigla"));
                clube.setCnpj(resultSet.getString("cnpj"));
                clube.setEstadio(resultSet.getString("estadio"));
                clube.setOrcamento(resultSet.getDouble("orcamento"));
                resultado.add(clube);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }
}
