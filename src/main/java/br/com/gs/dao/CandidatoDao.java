package br.com.gs.dao;

import br.com.gs.exception.EntidadeNaoEcontradaException;
import br.com.gs.factory.ConnectionFactory;
import br.com.gs.model.Candidato;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidatoDao {

    private Connection conexao;

    public CandidatoDao() throws SQLException {
        conexao = ConnectionFactory.getConnection();
    }

    public void cadastrar(Candidato candidato) throws SQLException {
        String sql = "INSERT INTO candidatos (nome, email, telefone, area_atuacao, anos_experiencia, formacao) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement stm = conexao.prepareStatement(sql, new String[]{"id"});

        stm.setString(1, candidato.getNome());
        stm.setString(2, candidato.getEmail());
        stm.setString(3, candidato.getTelefone());
        stm.setString(4, candidato.getAreaAtuacao());
        stm.setInt(5, candidato.getAnosExperiencia());
        stm.setString(6, candidato.getFormacao());

        stm.executeUpdate();

        ResultSet keys = stm.getGeneratedKeys();
        if (keys.next()) {
            candidato.setId(keys.getInt(1));
        }
    }

    public Candidato pesquisar(int id) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "SELECT * FROM candidatos WHERE id = ?";
        PreparedStatement stm = conexao.prepareStatement(sql);
        stm.setInt(1, id);

        ResultSet rs = stm.executeQuery();

        if (!rs.next())
            throw new EntidadeNaoEcontradaException("Candidato não encontrado");

        return new Candidato(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("telefone"),
                rs.getString("area_atuacao"),
                rs.getInt("anos_experiencia"),
                rs.getString("formacao")
        );
    }

    public List<Candidato> listar() throws SQLException {
        List<Candidato> lista = new ArrayList<>();

        String sql = "SELECT * FROM candidatos";
        PreparedStatement stm = conexao.prepareStatement(sql);

        ResultSet rs = stm.executeQuery();

        while (rs.next()) {
            lista.add(new Candidato(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("email"),
                    rs.getString("telefone"),
                    rs.getString("area_atuacao"),
                    rs.getInt("anos_experiencia"),
                    rs.getString("formacao")
            ));
        }

        return lista;
    }

    public void atualizar(Candidato candidato) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "UPDATE candidatos SET nome = ?, email = ?, telefone = ?, area_atuacao = ?, anos_experiencia = ?, formacao = ? " +
                "WHERE id = ?";

        PreparedStatement stm = conexao.prepareStatement(sql);

        stm.setString(1, candidato.getNome());
        stm.setString(2, candidato.getEmail());
        stm.setString(3, candidato.getTelefone());
        stm.setString(4, candidato.getAreaAtuacao());
        stm.setInt(5, candidato.getAnosExperiencia());
        stm.setString(6, candidato.getFormacao());
        stm.setInt(7, candidato.getId());

        int linhas = stm.executeUpdate();

        if (linhas == 0)
            throw new EntidadeNaoEcontradaException("Candidato não encontrado para atualização");
    }

    public void remover(int id) throws SQLException, EntidadeNaoEcontradaException {
        String sql = "DELETE FROM candidatos WHERE id = ?";
        PreparedStatement stm = conexao.prepareStatement(sql);
        stm.setInt(1, id);

        int linhas = stm.executeUpdate();

        if (linhas == 0)
            throw new EntidadeNaoEcontradaException("Candidato não encontrado para remoção");
    }

    public void fecharConexao() throws SQLException {
        conexao.close();
    }
}

