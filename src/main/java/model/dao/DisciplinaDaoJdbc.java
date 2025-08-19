package model.dao;

import model.Curso;
import model.Disciplina;
import model.Turma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaDaoJdbc implements InterfaceDao<Disciplina> {

    private static Connection conn;

    public DisciplinaDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }

    @Override
    public void incluir(Disciplina entidade) throws Exception {
        String sql = "INSERT INTO Disciplina (id, nome, curso_id, turma_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.setString(2, entidade.getNome());
            ps.setInt(3, entidade.getCurso().getId());
            ps.setInt(4, entidade.getTurma().getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void editar(Disciplina entidade) throws Exception {
        String sql = "UPDATE Disciplina SET nome = ?, curso_id = ?, turma_id = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade.getNome());
            ps.setInt(2, entidade.getCurso().getId());
            ps.setInt(3, entidade.getTurma().getId());
            ps.setInt(4, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(Disciplina entidade) throws Exception {
        String sql = "DELETE FROM Disciplina WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public Disciplina pesquisarPorId(int id) throws Exception {
        String sql = "SELECT d.*, c.nome AS curso_nome, t.nome AS turma_nome " +
                "FROM Disciplina d " +
                "JOIN Curso c ON d.curso_id = c.id " +
                "JOIN Turma t ON d.turma_id = t.id " +
                "WHERE d.id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Disciplina d = new Disciplina();
                    d.setId(rs.getInt("id"));
                    d.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(rs.getInt("curso_id"));
                    curso.setNome(rs.getString("curso_nome"));
                    d.setCurso(curso);

                    Turma turma = new Turma();
                    turma.setId(rs.getInt("turma_id"));
                    turma.setNome(rs.getString("turma_nome"));
                    d.setTurma(turma);

                    return d;
                }
            }
        }
        return null;
    }

    @Override
    public List<Disciplina> listar(String param) throws Exception {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT d.*, c.nome AS curso_nome, t.nome AS turma_nome " +
                "FROM Disciplina d " +
                "JOIN Curso c ON d.curso_id = c.id " +
                "JOIN Turma t ON d.turma_id = t.id";

        if (param != null && !param.isEmpty()) {
            sql += " WHERE LOWER(d.nome) LIKE ? OR LOWER(c.nome) LIKE ? OR LOWER(t.nome) LIKE ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (param != null && !param.isEmpty()) {
                String filtro = "%" + param.toLowerCase() + "%";
                ps.setString(1, filtro);
                ps.setString(2, filtro);
                ps.setString(3, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Disciplina d = new Disciplina();
                    d.setId(rs.getInt("id"));
                    d.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(rs.getInt("curso_id"));
                    curso.setNome(rs.getString("curso_nome"));
                    d.setCurso(curso);

                    Turma turma = new Turma();
                    turma.setId(rs.getInt("turma_id"));
                    turma.setNome(rs.getString("turma_nome"));
                    d.setTurma(turma);

                    lista.add(d);
                }
            }
        }
        return lista;
    }

    // Método utilitário para buscar disciplinas por turma
    public static List<Disciplina> buscarPorTurmaId(int turmaId) throws Exception {
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT d.*, c.nome AS curso_nome " +
                "FROM Disciplina d " +
                "JOIN Curso c ON d.curso_id = c.id " +
                "WHERE d.turma_id = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, turmaId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Disciplina d = new Disciplina();
                    d.setId(rs.getInt("id"));
                    d.setNome(rs.getString("nome"));

                    Curso curso = new Curso();
                    curso.setId(rs.getInt("curso_id"));
                    curso.setNome(rs.getString("curso_nome"));
                    d.setCurso(curso);

                    Turma turma = new Turma();
                    turma.setId(turmaId);
                    d.setTurma(turma);

                    lista.add(d);
                }
            }
        }
        return lista;
    }
}
