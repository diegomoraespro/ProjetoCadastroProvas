
package model;

public class Disciplina {
    private int id;
    private String nome;
    private Curso curso;
    private Turma turma = new Turma();

    public Disciplina(String nome) {
        this.nome = nome;
    }

    public Disciplina(int id, String nome, Curso curso, Turma turma) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.turma = turma;
    }


    public Disciplina() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }


    
    @Override
    public String toString() {
        return nome;
    }
    
    
}
