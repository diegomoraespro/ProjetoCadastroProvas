package controller;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import model.*;
import model.dao.*;
import model.sessao.Sessao;
import start.App;

public class CadastroProvasController implements Initializable {

    @FXML private AnchorPane root;
    @FXML private Button btnSair;
    @FXML private Button btnProvasMarcadas;
    @FXML private VBox vBoxCurso;
    @FXML private ComboBox<Curso> comboCurso;
    @FXML private VBox vBoxLocal;
    @FXML private ComboBox<Turma> comboTurma;
    @FXML private VBox vBoxTurma;
    @FXML private ComboBox<Disciplina> comboDisciplina;
    @FXML private VBox vBoxDisciplina;
    @FXML private ComboBox<Local> ajustarLocal;
    @FXML private VBox vBoxHora;
    @FXML private ComboBox<LocalTime> ajustarHora;
    @FXML private VBox vBoxData;
    @FXML private DatePicker ajustarData;
    @FXML private Button btnMarcarProva;
    @FXML private VBox vBoxProvas;
    @FXML private Button btnAreaAdmin;
    @FXML private Button btnEditarProva;

    private static Provas provaSelecionada;

    private LocalDaoJdbc localDao;
    private CursoDaoJdbc cursoDao;
    private DisciplinaDaoJdbc disciplinaDao;
    private TurmaDaoJdbc turmaDao;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.localDao = new LocalDaoJdbc();
            this.cursoDao = new CursoDaoJdbc();
            this.disciplinaDao = new DisciplinaDaoJdbc();
            this.turmaDao = new TurmaDaoJdbc();

            carregarCursos();
            carregarLocais();
            carregarHorarios();

            Provas prova = getProvaSelecionada();
            if (prova != null) {
                Curso curso = prova.getDisciplina().getCurso();
                Turma turma = prova.getDisciplina().getTurma();
                Disciplina disciplina = prova.getDisciplina();
                Local local = prova.getLocal();

                comboCurso.setValue(curso);
                carregarTurmasDoCurso(curso);
                comboTurma.setValue(turma);
                carregarDisciplinasDaTurma(turma);
                comboDisciplina.setValue(disciplina);
                ajustarLocal.setValue(local);
                ajustarData.setValue(prova.getDataHora().toLocalDate());
                ajustarHora.setValue(prova.getDataHora().toLocalTime());
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void carregarCursos() throws Exception {
        List<Curso> cursos = cursoDao.listar(null);
        comboCurso.setItems(FXCollections.observableArrayList(cursos));
    }

    private void carregarLocais() throws Exception {
        List<Local> locais = localDao.listar(null);
        ajustarLocal.setItems(FXCollections.observableArrayList(locais));
    }

    private void carregarHorarios() {
        List<LocalTime> horarios = new ArrayList<>();
        for (int hora = 8; hora <= 22; hora++) {
            horarios.add(LocalTime.of(hora, 0));
        }
        ajustarHora.setItems(FXCollections.observableArrayList(horarios));

        ajustarHora.setCellFactory(c -> new ListCell<>() {
            @Override
            protected void updateItem(LocalTime item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.toString());
            }
        });

        ajustarHora.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(LocalTime item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.toString());
            }
        });
    }

    private void carregarTurmasDoCurso(Curso curso) {
        if (curso == null) {
            comboTurma.getItems().clear(); // limpa combo se curso for null
            return; // sai do método
        }
        try {
            List<Turma> turmas = turmaDao.buscarPorCursoId(curso.getId());
            comboTurma.setItems(FXCollections.observableArrayList(turmas));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void carregarDisciplinasDaTurma(Turma turma) {
        if (turma == null) {
            comboDisciplina.getItems().clear();  // limpa o combo, já que não tem turma selecionada
            return;
        }
        try {
            List<Disciplina> disciplinas = disciplinaDao.buscarPorTurmaId(turma.getId());
            comboDisciplina.setItems(FXCollections.observableArrayList(disciplinas));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void limparCampos() {
        comboCurso.getSelectionModel().clearSelection();
        comboTurma.getItems().clear();
        comboDisciplina.getItems().clear();
        ajustarLocal.getSelectionModel().clearSelection();
        ajustarData.setValue(null);
        ajustarHora.getSelectionModel().clearSelection();
    }

    public static void setProvaSelecionada(Provas prova) {
        provaSelecionada = prova;
    }

    public static Provas getProvaSelecionada() {
        return provaSelecionada;
    }

    @FXML
    private void btnSairOnAction(ActionEvent event) throws IOException {
        App.setRoot("LoginProfessor");
    }

    @FXML
    private void btnMarcarProvaOnAction(ActionEvent event) throws Exception {
        Curso curso = comboCurso.getValue();
        Turma turma = comboTurma.getValue();
        Disciplina disciplina = comboDisciplina.getValue();
        Local local = ajustarLocal.getValue();
        LocalDate data = ajustarData.getValue();
        LocalTime hora = ajustarHora.getValue();

        if (curso == null || turma == null || disciplina == null || local == null || data == null || hora == null) {
            mostrarAlerta("Campos incompletos", "Por favor, preencha todos os campos antes de marcar a prova.");
            return;
        }

        LocalDateTime dataHora = LocalDateTime.of(data, hora);
        Provas prova = new Provas();
        prova.setDisciplina(disciplina);
        prova.setLocal(local);
        prova.setDataHora(dataHora);
        prova.setProfessor(Sessao.getInstance().getProfessorLogado());

        new ProvaDaoJdbc().incluir(prova);

        mostrarAlerta("Sucesso", "Prova marcada com sucesso!");
        limparCampos();
        App.setRoot("ProvasMarcadas");
    }

    @FXML
    private void btnEditarProvaOnAction(ActionEvent event) throws Exception {
        Curso curso = comboCurso.getValue();
        Turma turma = comboTurma.getValue();
        Disciplina disciplina = comboDisciplina.getValue();
        Local local = ajustarLocal.getValue();
        LocalDate data = ajustarData.getValue();
        LocalTime hora = ajustarHora.getValue();

        if (curso == null || turma == null || disciplina == null || local == null || data == null || hora == null) {
            mostrarAlerta("Campos incompletos", "Por favor, preencha todos os campos antes de editar a prova.");
            return;
        }

        Provas prova = getProvaSelecionada();
        if (prova == null) {
            mostrarAlerta("Erro", "Nenhuma prova selecionada para edição.");
            return;
        }

        prova.setDisciplina(disciplina);
        prova.setLocal(local);
        prova.setDataHora(LocalDateTime.of(data, hora));
        prova.setProfessor(Sessao.getInstance().getProfessorLogado());

        new ProvaDaoJdbc().editar(prova);

        mostrarAlerta("Sucesso", "Prova editada com sucesso!");
        limparCampos();
        App.setRoot("ProvasMarcadas");
    }

    @FXML
    private void btnProvasMarcadasOnAction(ActionEvent event) throws Exception {
        App.setRoot("ProvasMarcadas");
    }

    @FXML
    private void btnAreaAdminOnAction(ActionEvent event) throws IOException {
        App.setRoot("AreaAdministrador");
    }

    @FXML
    private void onCursoSelecionado(ActionEvent event) throws Exception {
        Curso curso = comboCurso.getValue();
        carregarTurmasDoCurso(curso);
    }

    @FXML
    private void onTurmaSelecionado(ActionEvent event) throws Exception {
        Turma turma = comboTurma.getValue();
        carregarDisciplinasDaTurma(turma);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
