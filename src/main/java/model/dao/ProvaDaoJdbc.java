package model.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.*;
import java.time.LocalDateTime;

public class ProvaDaoJdbc implements InterfaceDao<Provas> {

    private Connection conn;

    public ProvaDaoJdbc() throws Exception {
        this.conn = ConnFactory.getConnection();
    }

    private int buscarIdPorNome(String tabela, String nome) throws Exception {
        String sql = "SELECT id FROM " + tabela + " WHERE nome = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                } else {
                    throw new Exception("Não encontrado na tabela " + tabela + ": " + nome);
                }
            }
        }
    }

    public void incluir(Provas entidade) throws Exception {
    PreparedStatement ps = null;
    try {
        String sql = "INSERT INTO Provas (datahora, local_id, disciplina_id, professor_id) VALUES (?, ?, ?, ?)";
        ps = conn.prepareStatement(sql);

        // Buscar os IDs necessários
        int localId = buscarIdPorNome("Local", entidade.getLocal().getNome());
        int disciplinaId = buscarIdPorNome("Disciplina", entidade.getDisciplina().getNome());

        // Setar os parâmetros na ordem do SQL
        ps.setTimestamp(1, Timestamp.valueOf(entidade.getDataHora()));
        ps.setInt(2, localId);                                         
        ps.setInt(3, disciplinaId);                                     
        ps.setInt(4, entidade.getProfessor().getId());                  

        ps.executeUpdate();
    } finally {
        if (ps != null) ps.close();
    }
}


    @Override
    public void editar(Provas entidade) throws Exception {
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement(
                "UPDATE Provas SET professor_id = ?, dataHora = ?, disciplina_id = ?, local_id = ? WHERE id = ?"
            );

            int disciplinaId = buscarIdPorNome("Disciplina", entidade.getDisciplina().getNome());
            int localId = buscarIdPorNome("Local", entidade.getLocal().getNome());

            ps.setInt(1, entidade.getProfessor().getId());
            ps.setTimestamp(2, Timestamp.valueOf(entidade.getDataHora()));
            ps.setInt(3, disciplinaId);
            ps.setInt(4, localId);
            ps.setInt(5, entidade.getId());

            ps.executeUpdate();
        } finally {
            if (ps != null) ps.close();
        }
    }

    @Override
    public void excluir(Provas entidade) throws Exception {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Provas WHERE id = ?")) {
            ps.setInt(1, entidade.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public Provas pesquisarPorId(int id) throws Exception {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(
                    "SELECT p.id AS prova_id, p.dataHora, " +
                            "prof.id_professor, prof.nome AS professor_nome, " +
                            "t.id AS turma_id, t.nome AS turma_nome, " +
                            "d.id AS disciplina_id, d.nome AS disciplina_nome, " +
                            "c.id AS curso_id, c.nome AS curso_nome, " +
                            "l.id AS local_id, l.nome AS local_nome " +
                            "FROM Provas p " +
                            "JOIN Professores prof ON p.professor_id = prof.id_professor " +
                            "JOIN Turma t ON p.turma_id = t.id " +
                            "JOIN Disciplina d ON p.disciplina_id = d.id " +
                            "JOIN Curso c ON p.curso_id = c.id " +
                            "JOIN Local l ON p.local_id = l.id " +
                            "WHERE p.id = ?"
            );
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                Provas prova = new Provas();
                prova.setId(rs.getInt("prova_id"));
                prova.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());

                Professores professor = new Professores();
                professor.setId(rs.getInt("id_professor"));
                professor.setNome(rs.getString("professor_nome"));
                prova.setProfessor(professor);

                Turma turma = new Turma();
                turma.setId(rs.getInt("turma_id"));
                turma.setNome(rs.getString("turma_nome"));
                prova.getDisciplina().setTurma(turma);

                Disciplina disciplina = new Disciplina();
                disciplina.setId(rs.getInt("disciplina_id"));
                disciplina.setNome(rs.getString("disciplina_nome"));
                prova.setDisciplina(disciplina);

                Curso curso = new Curso();
                curso.setId(rs.getInt("curso_id"));
                curso.setNome(rs.getString("curso_nome"));
                prova.getDisciplina().setCurso(curso);

                Local local = new Local();
                local.setId(rs.getInt("local_id"));
                local.setNome(rs.getString("local_nome"));
                prova.setLocal(local);

                return prova;
            }
            return null;
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
    }

    @Override
public List<Provas> listar(String param) throws Exception {
    List<Provas> lista = new ArrayList<>();

    String sql = "SELECT " +
            "p.id AS prova_id, " +
            "t.id AS turma_id, t.nome AS turma, " +
            "d.id AS disciplina_id, d.nome AS disciplina, " +
            "c.id AS curso_id, c.nome AS curso, " +
            "p.dataHora, " +
            "prof.id AS id_professor, prof.nome AS professor_nome, " +
            "l.id AS local_id, l.nome AS local " +
            "FROM Provas p " +
            "JOIN Professores prof ON p.professor_id = prof.id " +
            "JOIN Disciplina d ON p.disciplina_id = d.id " +
            "JOIN Turma t ON d.turma_id = t.id " +
            "JOIN Curso c ON d.curso_id = c.id " +
            "JOIN Local l ON p.local_id = l.id ";

    boolean temFiltro = param != null && !param.trim().isEmpty();
    if (temFiltro) {
        sql += " WHERE LOWER(d.nome) LIKE ? " +
                "OR LOWER(t.nome) LIKE ? " +
                "OR LOWER(prof.nome) LIKE ? " +
                "OR LOWER(c.nome) LIKE ? " +
                "OR LOWER(l.nome) LIKE ? " +
                "OR DATE(p.dataHora) LIKE ? ";
    }

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        if (temFiltro) {
            String filtro = "%" + param.toLowerCase() + "%";
            ps.setString(1, filtro); // disciplina
            ps.setString(2, filtro); // turma
            ps.setString(3, filtro); // professor
            ps.setString(4, filtro); // curso
            ps.setString(5, filtro); // local
            ps.setString(6, filtro); // data
        }

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Provas prova = new Provas();
                prova.setId(rs.getInt("prova_id"));
                prova.setDataHora(rs.getTimestamp("dataHora").toLocalDateTime());

                Turma turma = new Turma();
                turma.setId(rs.getInt("turma_id"));
                turma.setNome(rs.getString("turma"));

                Curso curso = new Curso();
                curso.setId(rs.getInt("curso_id"));
                curso.setNome(rs.getString("curso"));

                Disciplina disciplina = new Disciplina();
                disciplina.setId(rs.getInt("disciplina_id"));
                disciplina.setNome(rs.getString("disciplina"));
                // Setando turma e curso em disciplina antes de setar na prova
                disciplina.setTurma(turma);
                disciplina.setCurso(curso);

                prova.setDisciplina(disciplina);

                Professores professor = new Professores();
                professor.setId(rs.getInt("id_professor"));
                professor.setNome(rs.getString("professor_nome"));
                prova.setProfessor(professor);

                Local local = new Local();
                local.setId(rs.getInt("local_id"));
                local.setNome(rs.getString("local"));
                prova.setLocal(local);

                lista.add(prova);
            }
        }
    }

    return lista;
}
}