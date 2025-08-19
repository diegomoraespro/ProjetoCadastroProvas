package model.dao;

import model.Turma;
import model.Curso;
import java.sql.*;
import java.util.*;

public class TurmaDaoJdbc implements InterfaceDao<Turma> {

    private static Connection conn;

    public TurmaDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }

    @Override
    public void incluir(Turma entidade) throws Exception {
        String sql = "INSERT INTO Turma (id, nome, curso_id) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.setString(2, entidade.getNome());
            ps.setInt(3, entidade.getCurso().getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void editar(Turma entidade) throws Exception {
        String sql = "UPDATE Turma SET nome = ?, curso_id = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade.getNome());
            ps.setInt(2, entidade.getCurso().getId());
            ps.setInt(3, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(Turma entidade) throws Exception {
        String sql = "DELETE FROM Turma WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public Turma pesquisarPorId(int id) throws Exception {
        String sql = "SELECT t.*, c.nome AS curso_nome FROM Turma t JOIN Curso c ON t.curso_id = c.id WHERE t.id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Turma turma = new Turma();
                    turma.setId(rs.getInt("id"));
                    turma.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(rs.getInt("curso_id"));
                    curso.setNome(rs.getString("curso_nome"));
                    turma.setCurso(curso);

                    return turma;
                }
            }
        }
        return null;
    }

    @Override
    public List<Turma> listar(String param) throws Exception {
        List<Turma> lista = new ArrayList<>();
        String sql = "SELECT t.*, c.nome AS curso_nome FROM Turma t JOIN Curso c ON t.curso_id = c.id";

        if (param != null && !param.isEmpty()) {
            sql += " WHERE LOWER(t.nome) LIKE ? OR LOWER(c.nome) LIKE ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (param != null && !param.isEmpty()) {
                String filtro = "%" + param.toLowerCase() + "%";
                ps.setString(1, filtro);
                ps.setString(2, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Turma turma = new Turma();
                    turma.setId(rs.getInt("id"));
                    turma.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(rs.getInt("curso_id"));
                    curso.setNome(rs.getString("curso_nome"));
                    turma.setCurso(curso);

                    lista.add(turma);
                }
            }
        }

        return lista;
    }

    // Método utilitário para buscar turmas por cursoId
    public static List<Turma> buscarPorCursoId(int cursoId) throws Exception {
        List<Turma> lista = new ArrayList<>();
        String sql = "SELECT * FROM Turma WHERE curso_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Turma turma = new Turma();
                    turma.setId(rs.getInt("id"));
                    turma.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(cursoId);
                    turma.setCurso(curso);

                    lista.add(turma);
                }
            }
        }

        return lista;
    }
}
