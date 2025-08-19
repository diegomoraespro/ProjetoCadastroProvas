package model.dao;

import java.sql.*;
import java.util.*;
import model.Curso;

public class CursoDaoJdbc implements InterfaceDao<Curso> {

    private Connection conn;

    public CursoDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }

    @Override
    public void incluir(Curso entidade) throws Exception {
        String sql = "INSERT INTO Curso (id, nome) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.setString(2, entidade.getNome());
            ps.executeUpdate();
        }
    }

    @Override
    public void editar(Curso entidade) throws Exception {
        String sql = "UPDATE Curso SET nome = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade.getNome());
            ps.setInt(2, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(Curso entidade) throws Exception {
        String sql = "DELETE FROM Curso WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public Curso pesquisarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Curso WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Curso curso = new Curso();
                    curso.setId(rs.getInt("id"));
                    curso.setNome(rs.getString("nome"));
                    return curso;
                }
            }
        }
        return null;
    }

    @Override
    public List<Curso> listar(String param) throws Exception {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM Curso";

        if (param != null && !param.isEmpty()) {
            sql += " WHERE LOWER(nome) LIKE ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (param != null && !param.isEmpty()) {
                ps.setString(1, "%" + param.toLowerCase() + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Curso curso = new Curso();
                    curso.setId(rs.getInt("id"));
                    curso.setNome(rs.getString("nome"));
                    lista.add(curso);
                }
            }
        }

        return lista;
    }
}
