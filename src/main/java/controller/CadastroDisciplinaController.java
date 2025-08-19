package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import model.Disciplina;
import model.dao.DaoFactory;
import model.dao.DisciplinaDaoJdbc;
import start.App;

public class CadastroDisciplinaController implements Initializable {

    @FXML private AnchorPane root;
    @FXML private VBox vboxColor;

    @FXML private TableView<Disciplina> tabelaCadastroDisciplina;
    @FXML private TableColumn<Disciplina, String> colIdDisciplina;
    @FXML private TableColumn<Disciplina, String> colNomeDisciplina;
    @FXML private TableColumn<Disciplina, String> colCurso;
    @FXML private TableColumn<Disciplina, String> colTurma;

    @FXML private TextField txtFiltro;
    @FXML private Button btnExcluir;
    @FXML private Button btnVoltar;
    @FXML private Button btnFiltrar;

    private List<Disciplina> listaDisciplinas;
    private ObservableList<Disciplina> observableListDisciplinas;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colIdDisciplina.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(cellData.getValue().getId()))
        );

        colNomeDisciplina.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getNome())
        );

        colCurso.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getCurso() != null
                                ? cellData.getValue().getCurso().getNome()
                                : ""
                )
        );

        colTurma.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getTurma() != null
                                ? cellData.getValue().getTurma().getNome()
                                : ""
                )
        );

        carregarDisciplinas("");
    }


    @FXML
    private void btnExcluirOnAction(ActionEvent event) {
        Disciplina disciplinaSelecionada = tabelaCadastroDisciplina.getSelectionModel().getSelectedItem();
        if (disciplinaSelecionada != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Exclusão");
            alert.setContentText("Deseja excluir a disciplina \"" + disciplinaSelecionada.getNome() + "\"?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    DisciplinaDaoJdbc dao = DaoFactory.novoDisciplinaDao();
                    dao.excluir(disciplinaSelecionada);
                    carregarDisciplinas("");
                } catch (Exception e) {
                    mostrarAlerta("Erro", "Erro ao excluir: " + e.getMessage());
                }
            }
        } else {
            mostrarAlerta("Seleção", "Nenhuma disciplina selecionada para exclusão.");
        }
    }

    @FXML
    private void btnVoltarOnAction(ActionEvent event) throws IOException {
        App.setRoot("TipoCadastro");
    }

    @FXML
    private void btnFiltrarOnAction(ActionEvent event) {
        carregarDisciplinas(txtFiltro.getText());
        txtFiltro.clear();
    }

    private void carregarDisciplinas(String filtro) {
        try {
            DisciplinaDaoJdbc dao = DaoFactory.novoDisciplinaDao();
            listaDisciplinas = dao.listar(filtro);
        } catch (Exception e) {
            System.err.println("Erro ao carregar disciplinas: " + e.getMessage());
            listaDisciplinas = new ArrayList<>();
        }

        observableListDisciplinas = FXCollections.observableArrayList(listaDisciplinas);
        tabelaCadastroDisciplina.setItems(observableListDisciplinas);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
