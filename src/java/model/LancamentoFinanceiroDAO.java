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

public class LancamentoFinanceiroDAO extends DataAccessObject<LancamentoFinanceiro> {

    @Override
    public void insert(LancamentoFinanceiro t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "INSERT INTO lancamento_financeiro (id, clube_id, descricao, tipo, categoria, valor, data_competencia) VALUES (?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getId());
            preparedStatement.setInt(2, t.getClubeId());
            preparedStatement.setString(3, t.getDescricao());
            preparedStatement.setString(4, t.getTipo());
            preparedStatement.setString(5, t.getCategoria());
            preparedStatement.setDouble(6, t.getValor());
            preparedStatement.setString(7, t.getDataCompetencia());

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
    public void update(LancamentoFinanceiro t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "UPDATE lancamento_financeiro SET clube_id = ?, descricao = ?, tipo = ?, categoria = ?, valor = ?, data_competencia = ? WHERE id = ?";
            preparedStatement = connection.prepareStatement(dml);

            preparedStatement.setInt(1, t.getClubeId());
            preparedStatement.setString(2, t.getDescricao());
            preparedStatement.setString(3, t.getTipo());
            preparedStatement.setString(4, t.getCategoria());
            preparedStatement.setDouble(5, t.getValor());
            preparedStatement.setString(6, t.getDataCompetencia());
            preparedStatement.setInt(7, t.getId());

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
    public void delete(LancamentoFinanceiro t) throws Exception {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = DataBaseConnections.getInstance().getConnection();
            String dml = "DELETE FROM lancamento_financeiro WHERE id = ?";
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
    public LancamentoFinanceiro getUnique(Object... values) throws Exception {
        LancamentoFinanceiro resultado = null;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, clube_id, descricao, tipo, categoria, valor, data_competencia FROM lancamento_financeiro WHERE id = ?";
            connection = DataBaseConnections.getInstance().getConnection();
            preparedStatement = connection.prepareStatement(dql);
            preparedStatement.setInt(1, (int) values[0]);

            if ("true".equals(AppConfig.getInstance().getConfig("settings", "verbose"))) {
                System.out.println(preparedStatement);
            }

            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                resultado = mapearLancamento(resultSet);
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (preparedStatement != null) preparedStatement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    @Override
    public ArrayList<LancamentoFinanceiro> getAll() throws Exception {
        ArrayList<LancamentoFinanceiro> resultado = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        try {
            String dql = "SELECT id, clube_id, descricao, tipo, categoria, valor, data_competencia FROM lancamento_financeiro";
            connection = DataBaseConnections.getInstance().getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(dql);

            while (resultSet.next()) {
                resultado.add(mapearLancamento(resultSet));
            }
        } finally {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            DataBaseConnections.getInstance().closeConnection(connection);
        }
        return resultado;
    }

    private LancamentoFinanceiro mapearLancamento(ResultSet resultSet) throws Exception {
        LancamentoFinanceiro lf = new LancamentoFinanceiro(resultSet.getInt("id"));
        lf.setClubeId(resultSet.getInt("clube_id"));
        lf.setDescricao(resultSet.getString("descricao"));
        lf.setTipo(resultSet.getString("tipo"));
        lf.setCategoria(resultSet.getString("categoria"));
        lf.setValor(resultSet.getDouble("valor"));
        Date competencia = resultSet.getDate("data_competencia");
        if (competencia != null) lf.setDataCompetencia(competencia.toString());
        return lf;
    }
}
