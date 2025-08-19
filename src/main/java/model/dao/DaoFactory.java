/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import java.sql.Connection;

/**
 *
 * @author lefoly
 */
public class DaoFactory {
    
    public static ProvaDaoJdbc novoProvaDao() throws Exception {
        return new ProvaDaoJdbc();
    }    
    
    public static ProfessorDaoJdbc novoProfessorDao() throws Exception {
        return new ProfessorDaoJdbc();
    }    
    
    public static CursoDaoJdbc novoCursoDao() throws Exception {
        return new CursoDaoJdbc();
    }

    public static TurmaDaoJdbc novoTurmaDao() throws Exception {
        return new TurmaDaoJdbc();
    }

    public static DisciplinaDaoJdbc novoDisciplinaDao() throws Exception {
        return new DisciplinaDaoJdbc();
    }

    
    public static Connection getConnection() throws Exception {
    return ConnFactory.getConnection();
}


    public static LocalDaoJdbc novoLocalDao() throws Exception {
        return new LocalDaoJdbc();
    }
}
