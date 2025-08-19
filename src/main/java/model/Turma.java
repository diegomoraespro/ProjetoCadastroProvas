
package model;

public class Turma {
    private int id;
    private String nome;
    private Curso curso;
    
    public String getNome() {
        return nome;
    }
    
    public Turma(String nome) {
        this.nome = nome;
    }

    public Turma(int id, String nome, Curso curso) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
    }

    public Turma(){

    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString()  {
        return nome;

    }

    
    
}