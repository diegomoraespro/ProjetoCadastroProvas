package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import model.Curso;
import model.Disciplina;
import model.Local;
import model.Turma;
import model.dao.*;
import start.App;

public class AreaAdministradorController implements Initializable {
/*
    private static Curso cursoSelecionado;

    public static void setCursoSelecionado(Curso curso) {
        AreaAdministradorController.cursoSelecionado = curso;
    }

    public static Curso getCursoSelecionado() {
        return cursoSelecionado;
    }
*/
    @FXML
    private AnchorPane root;
    @FXML
    private TextField txtidLocal;
    @FXML
    private TextField txtnomeLocal;
    @FXML
    private TextField txtidCurso;
    @FXML
    private TextField txtnomeCurso;
    @FXML
    private TextField txtidDisciplina;
    @FXML
    private TextField txtnomeDisciplina;
    @FXML
    private TextField txtidTurma;
    @FXML
    private TextField txtnomeTurma;
    @FXML
    private TextField txtidCursoDaTurma;
    @FXML
    private TextField txtidCursoDaDisciplina;
    @FXML
    private TextField txtidTurmaDaDisciplina;
    @FXML
    private Button btnVerCadastro;
    @FXML
    private Button btnVoltar;
    @FXML
    private Button btnEnviarLocal;
    @FXML
    private Button btnEnviarCurso;
    @FXML
    private Button btnEnviarTurma;
    @FXML
    private Button btnEnviarDisciplina;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        /*

        Curso curso = getCursoSelecionado();
        if (curso != null) {
            txtidCurso.setText(String.valueOf(curso.getId()));
            txtnomeCurso.setText(curso.getNome());
        }

         */
    }

    @FXML
    private void btnVerCadastroOnAction(ActionEvent event) throws IOException {
        App.setRoot("TipoCadastro");
    }

    @FXML
    private void btnVoltarOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroProvas");
    }

    @FXML
    private void btnEnviarLocalOnAction(ActionEvent event) {
        try {
            String idText = txtidLocal.getText();
            String nome = txtnomeLocal.getText();

            if (idText.isBlank() || nome.isBlank()) {
                mostrarAlerta("Erro", "ID e nome do local não podem ser vazios.");
                return;
            }

            int id = Integer.parseInt(idText);

            Local local = new Local(id, nome);
            LocalDaoJdbc dao = new LocalDaoJdbc();
            dao.incluir(local);

            mostrarAlerta("Sucesso", "Local inserido com sucesso!");
            txtidLocal.clear();
            txtnomeLocal.clear();

        } catch (NumberFormatException nfe) {
            mostrarAlerta("Erro", "ID deve ser um número inteiro válido.");
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao inserir local: " + e.getMessage());
        }
    }

    @FXML
    private void btnEnviarCursoOnAction(ActionEvent event) {
        try {
            String idText = txtidCurso.getText();
            String nome = txtnomeCurso.getText();

            if (idText.isBlank() || nome.isBlank()) {
                mostrarAlerta("Erro", "ID e nome do curso não podem ser vazios.");
                return;
            }

            int id = Integer.parseInt(idText);

            Curso curso = new Curso(id, nome);
            CursoDaoJdbc dao = new CursoDaoJdbc();
            dao.incluir(curso);

            mostrarAlerta("Sucesso", "Curso inserido com sucesso!");
            txtidCurso.clear();
            txtnomeCurso.clear();

        } catch (NumberFormatException nfe) {
            mostrarAlerta("Erro", "ID deve ser um número inteiro válido.");
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao inserir curso: " + e.getMessage());
        }
    }

    @FXML
    private void btnEnviarTurmaOnAction(ActionEvent event) {
        try {
            String idText = txtidTurma.getText();
            String nome = txtnomeTurma.getText();
            String idCursoText = txtidCursoDaTurma.getText();

            if (idText.isBlank() || nome.isBlank() || idCursoText.isBlank()) {
                mostrarAlerta("Erro", "ID, nome da turma e ID do curso não podem ser vazios.");
                return;
            }

            int id = Integer.parseInt(idText);
            int idCurso = Integer.parseInt(idCursoText);

            Curso curso = new Curso(idCurso, null);
            Turma turma = new Turma(id, nome, curso);

            TurmaDaoJdbc dao = new TurmaDaoJdbc();
            dao.incluir(turma);

            mostrarAlerta("Sucesso", "Turma inserida com sucesso!");
            txtidTurma.clear();
            txtnomeTurma.clear();
            txtidCursoDaTurma.clear();

        } catch (NumberFormatException nfe) {
            mostrarAlerta("Erro", "IDs devem ser números inteiros válidos.");
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao inserir turma: " + e.getMessage());
        }
    }

    @FXML
    private void btnEnviarDisciplinaOnAction(ActionEvent event) {
        try {
            String idText = txtidDisciplina.getText();
            String nome = txtnomeDisciplina.getText();
            String idCursoText = txtidCursoDaDisciplina.getText();
            String idTurmaText = txtidTurmaDaDisciplina.getText();

            if (idText.isBlank() || nome.isBlank() || idCursoText.isBlank() || idTurmaText.isBlank()) {
                mostrarAlerta("Erro", "ID, nome da disciplina, ID do curso e ID da turma não podem ser vazios.");
                return;
            }

            int id = Integer.parseInt(idText);
            int idCurso = Integer.parseInt(idCursoText);
            int idTurma = Integer.parseInt(idTurmaText);

            Curso curso = new Curso(idCurso, null);
            Turma turma = new Turma(idTurma, null, curso);
            Disciplina disciplina = new Disciplina(id, nome, curso, turma);

            DisciplinaDaoJdbc dao = new DisciplinaDaoJdbc();
            dao.incluir(disciplina);

            mostrarAlerta("Sucesso", "Disciplina inserida com sucesso!");
            txtidDisciplina.clear();
            txtnomeDisciplina.clear();
            txtidCursoDaDisciplina.clear();
            txtidTurmaDaDisciplina.clear();

        } catch (NumberFormatException nfe) {
            mostrarAlerta("Erro", "IDs devem ser números inteiros válidos.");
        } catch (Exception e) {
            mostrarAlerta("Erro", "Erro ao inserir disciplina: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
