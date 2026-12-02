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

public class ContratoDAO extends DataAccessObject<Contrato> {

    @Override
    public void insert(Contrato t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO contrato (id, clube_id, atleta_id, salario, multa_rescisoria, data_inicio, data_fim, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setInt(2, t.getClubeId());
            preparedStatement.setInt(3, t.getAtletaId());
            preparedStatement.setDouble(4, t.getSalario());
            preparedStatement.setDouble(5, t.getMultaRescisoria());
            preparedStatement.setString(6, t.getDataInicio());
            preparedStatement.setString(7, t.getDataFim());
            preparedStatement.setString(8, t.getStatus());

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
    public void update(Contrato t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE contrato SET clube_id = ?, atleta_id = ?, salario = ?, multa_rescisoria = ?, data_inicio = ?, data_fim = ?, status = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getClubeId());
            preparedStatement.setInt(2, t.getAtletaId());
            preparedStatement.setDouble(3, t.getSalario());
            preparedStatement.setDouble(4, t.getMultaRescisoria());
            preparedStatement.setString(5, t.getDataInicio());
            preparedStatement.setString(6, t.getDataFim());
            preparedStatement.setString(7, t.getStatus());
            preparedStatement.setInt(8, t.getId());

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
    public void delete(Contrato t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM contrato WHERE id = ?";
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
    public Contrato getUnique(Object... values) throws Exception {
        Contrato resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, clube_id, atleta_id, salario, multa_rescisoria, data_inicio, data_fim, status FROM contrato WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = mapearContrato(resultSet);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<Contrato> getAll() throws Exception {
        ArrayList<Contrato> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, clube_id, atleta_id, salario, multa_rescisoria, data_inicio, data_fim, status FROM contrato";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                resultado.add(mapearContrato(resultSet));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    private Contrato mapearContrato(ResultSet resultSet) throws Exception {
        Contrato ct = new Contrato(resultSet.getInt("id"));
        ct.setClubeId(resultSet.getInt("clube_id"));
        ct.setAtletaId(resultSet.getInt("atleta_id"));
        ct.setSalario(resultSet.getDouble("salario"));
        ct.setMultaRescisoria(resultSet.getDouble("multa_rescisoria"));
        Date inicio = resultSet.getDate("data_inicio");
        Date fim = resultSet.getDate("data_fim");
        if (inicio != null) ct.setDataInicio(inicio.toString());
        if (fim != null) ct.setDataFim(fim.toString());
        ct.setStatus(resultSet.getString("status"));
        return ct;
    }
}
