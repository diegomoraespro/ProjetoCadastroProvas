/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.sessao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import model.Professores;

public class Sessao {
    private static Sessao instancia;
    private Professores professorLogado;

    private Sessao() {}

    public static Sessao getInstance() {
        if (instancia == null) {
            instancia = new Sessao();
        }
        return instancia;
    }

    public void setProfessorLogado(Professores professor) {
        this.professorLogado = professor;
    }

    public Professores getProfessorLogado() {
        return professorLogado;
    }
}


