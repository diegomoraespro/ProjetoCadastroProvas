package model.dao;

import model.Local;
import java.sql.*;
import java.util.*;

public class LocalDaoJdbc implements InterfaceDao<Local> {

    private Connection conn;

    public LocalDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }

    @Override
    public void incluir(Local entidade) throws Exception {
        String sql = "INSERT INTO Local (id, nome) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.setString(2, entidade.getNome());
            ps.executeUpdate();
        }
    }

    @Override
    public void editar(Local entidade) throws Exception {
        String sql = "UPDATE Local SET nome = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, entidade.getNome());
            ps.setInt(2, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void excluir(Local entidade) throws Exception {
        String sql = "DELETE FROM Local WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public Local pesquisarPorId(int id) throws Exception {
        String sql = "SELECT * FROM Local WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Local l = new Local();
                    l.setId(rs.getInt("id"));
                    l.setNome(rs.getString("nome"));
                    return l;
                }
            }
        }
        return null;
    }

    @Override
    public List<Local> listar(String param) throws Exception {
        List<Local> locais = new ArrayList<>();
        String sql = "SELECT * FROM Local";

        if (param != null && !param.isEmpty()) {
            sql += " WHERE LOWER(nome) LIKE ?";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (param != null && !param.isEmpty()) {
                ps.setString(1, "%" + param.toLowerCase() + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Local l = new Local();
                    l.setId(rs.getInt("id"));
                    l.setNome(rs.getString("nome"));
                    locais.add(l);
                }
            }
        }

        return locais;
    }
}
