/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.List;
import model.Professores;


public class ProfessorDaoJdbc implements InterfaceDao<Professores> {
    
        private Connection conn;

    public ProfessorDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }
    public void incluir(Professores entidade) throws Exception {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO Professores (id, nome, senha, email) VALUES(?, ?, ?, ?)");
            ps.setInt(1, entidade.getId());
            ps.setString(2, entidade.getNome());
            ps.setString(3, entidade.getSenha());
            ps.setString(4, entidade.getEmail());
            
            
            ps.execute();
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }

    @Override
    public void editar(Professores entidade) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void excluir(Professores entidade) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Professores pesquisarPorId(int id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Professores> listar(String param) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
   public Professores buscarPorLogin(String login) throws Exception {
    PreparedStatement ps = null;
    try {
        ps = conn.prepareStatement("SELECT * FROM Professores WHERE id = ?");
        ps.setInt(1, Integer.parseInt(login)); // Converte matrícula para int
        var rs = ps.executeQuery();
        if (rs.next()) {
            Professores p = new Professores();
            
            p.setId(rs.getInt("id"));
            p.setNome(rs.getString("nome"));
            p.setSenha(rs.getString("senha"));
            return p;
        } else {
            return null;
        }
    } finally {
        if (ps != null) ps.close();
    }
}

}




    


