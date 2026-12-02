package model;

import framework.config.AppConfig;
import framework.dao.DataAccessObject;
import framework.dao.DataBaseConnections;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class AtletaDAO extends DataAccessObject<Atleta> {

    @Override
    public void insert(Atleta t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO atleta (id, nome, cpf, data_nascimento, posicao, numero_camisa) VALUES (?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setString(2, t.getNome());
            preparedStatement.setString(3, t.getCpf());
            preparedStatement.setString(4, t.getDataNascimento());
            preparedStatement.setString(5, t.getPosicao());
            preparedStatement.setInt(6, t.getNumeroCamisa());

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
    public void update(Atleta t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE atleta SET nome = ?, cpf = ?, data_nascimento = ?, posicao = ?, numero_camisa = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setString(1, t.getNome());
            preparedStatement.setString(2, t.getCpf());
            preparedStatement.setString(3, t.getDataNascimento());
            preparedStatement.setString(4, t.getPosicao());
            preparedStatement.setInt(5, t.getNumeroCamisa());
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
    public void delete(Atleta t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM atleta WHERE id = ?";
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
    public Atleta getUnique(Object... values) throws Exception {
        Atleta resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, cpf, data_nascimento, posicao, numero_camisa FROM atleta WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = new Atleta(resultSet.getInt("id"));
                resultado.setNome(resultSet.getString("nome"));
                resultado.setCpf(resultSet.getString("cpf"));
                Date nasc = resultSet.getDate("data_nascimento");
                if (nasc != null) {
                    resultado.setDataNascimento(nasc.toString());
                }
                resultado.setPosicao(resultSet.getString("posicao"));
                resultado.setNumeroCamisa(resultSet.getInt("numero_camisa"));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<Atleta> getAll() throws Exception {
        ArrayList<Atleta> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, nome, cpf, data_nascimento, posicao, numero_camisa FROM atleta";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                Atleta atleta = new Atleta(resultSet.getInt("id"));
                atleta.setNome(resultSet.getString("nome"));
                atleta.setCpf(resultSet.getString("cpf"));
                Date nasc = resultSet.getDate("data_nascimento");
                if (nasc != null) {
                    atleta.setDataNascimento(nasc.toString());
                }
                atleta.setPosicao(resultSet.getString("posicao"));
                atleta.setNumeroCamisa(resultSet.getInt("numero_camisa"));
                resultado.add(atleta);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }
}
