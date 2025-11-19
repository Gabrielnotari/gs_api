package br.com.gs.dao;

import br.com.gs.exception.EntidadeNaoEcontradaException;
import br.com.gs.factory.ConnectionFactory;
import br.com.gs.model.Vaga;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VagaDao {

    private Connection conexao;

    public VagaDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    // CADASTRAR
    public void cadastrar(Vaga vaga) throws SQLException {
        String sql = "INSERT INTO vaga (titulo_vaga, area, senioridade, anos_experiencia, salario, status, descricao_vaga) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement stm = conexao.prepareStatement(sql, new String[]{"id"});

        stm.setString(1, vaga.getTituloVaga());
        stm.setString(2, vaga.getArea());
        stm.setString(3, vaga.getSenioridade());
        stm.setInt(4, vaga.getAnosExperiencia());
        stm.setBigDecimal(5, vaga.getSalario());
        stm.setString(6, vaga.getStatus());
        stm.setString(7, vaga.getDescricaoVaga());

        stm.executeUpdate();

        ResultSet keys = stm.getGeneratedKeys();
        if (keys.next()) {
            vaga.setId(keys.getInt(1));
        }
    }
    // PESQUISAR POR ID
    public Vaga pesquisar(int id) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "SELECT * FROM vaga WHERE id = ?";
        PreparedStatement stm = conexao.prepareStatement(sql);
        stm.setInt(1, id);

        ResultSet rs = stm.executeQuery();

        if (!rs.next())
            throw new EntidadeNaoEcontradaException("Vaga não encontrada");

        return new Vaga(
                rs.getInt("id"),
                rs.getString("titulo_vaga"),
                rs.getString("area"),
                rs.getString("senioridade"),
                rs.getInt("anos_experiencia"),
                rs.getBigDecimal("salario"),
                rs.getString("status"),
                rs.getString("descricao_vaga")
        );
    }

    // LISTAR TODAS
    public List<Vaga> listar() throws SQLException {
        List<Vaga> lista = new ArrayList<>();

        String sql = "SELECT * FROM vaga";
        PreparedStatement stm = conexao.prepareStatement(sql);

        ResultSet rs = stm.executeQuery();

        while (rs.next()) {
            lista.add(new Vaga(
                    rs.getInt("id"),
                    rs.getString("titulo_vaga"),
                    rs.getString("area"),
                    rs.getString("senioridade"),
                    rs.getInt("anos_experiencia"),
                    rs.getBigDecimal("salario"),
                    rs.getString("status"),
                    rs.getString("descricao_vaga")
            ));
        }

        return lista;
    }

    // ATUALIZAR
    public void atualizar(Vaga vaga) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "UPDATE vaga SET titulo_vaga = ?, area = ?, senioridade = ?, anos_experiencia = ?, salario = ?, status = ?, descricao_vaga = ? " +
                "WHERE id = ?";

        PreparedStatement stm = conexao.prepareStatement(sql);

        stm.setString(1, vaga.getTituloVaga());
        stm.setString(2, vaga.getArea());
        stm.setString(3, vaga.getSenioridade());
        stm.setInt(4, vaga.getAnosExperiencia());
        stm.setBigDecimal(5, vaga.getSalario());
        stm.setString(6, vaga.getStatus());
        stm.setString(7, vaga.getDescricaoVaga());
        stm.setInt(8, vaga.getId());

        int linhas = stm.executeUpdate();

        if (linhas == 0)
            throw new EntidadeNaoEcontradaException("Vaga não encontrada para atualização");
    }
    // REMOVER
    public void remover(int id) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "DELETE FROM vaga WHERE id = ?";
        PreparedStatement stm = conexao.prepareStatement(sql);
        stm.setInt(1, id);

        int linhas = stm.executeUpdate();

        if (linhas == 0)
            throw new EntidadeNaoEcontradaException("Vaga não encontrada para remoção");
    }

    // FECHAR CONEXÃO
    public void fecharConexao() throws SQLException {
        conexao.close();
    }
}

