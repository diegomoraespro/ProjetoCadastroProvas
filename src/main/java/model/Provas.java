/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;




public class Provas {
    private int id;
    private LocalDateTime dataHora;
    private Professores professor;
    private Disciplina disciplina = new Disciplina();
    private Local local;

    public Provas(int id, LocalDateTime dataHora, Professores professor, Disciplina disciplina, Local local) {
        this.id = id;
        this.dataHora = dataHora;
        this.professor = professor;
        this.disciplina = disciplina;
        this.local = local;
    }


    public Provas() {
      
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Professores getProfessor() {
        return professor;
    }

    public void setProfessor(Professores professor) {
        this.professor = professor;
    }

    

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    @Override
    public String toString() {
        return "Provas{" + "id=" + id + ", dataHora=" + dataHora + ", professor=" + professor + ", disciplina=" + disciplina + ", local=" + local + '}';
    }

    public String getTurma() {
    if (disciplina != null && disciplina.getTurma() != null) {
        return disciplina.getTurma().getNome();
    }
    return "";
}


    public String getCurso() {
    return (disciplina != null && disciplina.getCurso() != null)
           ? disciplina.getCurso().getNome() : "";
}

    
    
    

}