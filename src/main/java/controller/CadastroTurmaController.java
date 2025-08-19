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
import model.Turma;
import model.dao.DaoFactory;
import model.dao.TurmaDaoJdbc;
import start.App;

public class CadastroTurmaController implements Initializable {

    @FXML private AnchorPane root;
    @FXML private VBox vboxColor;

    @FXML private TableView<Turma> tabelaCadastroTurma;
    @FXML private TableColumn<Turma, String> colIdaTurma;
    @FXML private TableColumn<Turma, String> colNomeTurma;
    @FXML private TableColumn<Turma, String> colIdCurso;

    @FXML private TextField txtFiltro;
    @FXML private Button btnExcluir;
    @FXML private Button btnVoltar;
    @FXML private Button btnFiltrar;

    private List<Turma> listaTurmas;
    private ObservableList<Turma> observableListTurmas;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colIdaTurma.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(cellData.getValue().getId()))
        );

        colNomeTurma.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getNome())
        );

        colIdCurso.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getCurso() != null
                                ? cellData.getValue().getCurso().getNome()
                                : ""
                )
        );

        carregarTurmas("");
    }


    @FXML
    private void btnExcluirOnAction(ActionEvent event) {
        Turma turmaSelecionada = tabelaCadastroTurma.getSelectionModel().getSelectedItem();
        if (turmaSelecionada != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Exclusão");
            alert.setContentText("Deseja excluir a turma \"" + turmaSelecionada.getNome() + "\"?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    TurmaDaoJdbc dao = DaoFactory.novoTurmaDao();
                    dao.excluir(turmaSelecionada);
                    carregarTurmas("");
                } catch (Exception e) {
                    mostrarAlerta("Erro", "Erro ao excluir: " + e.getMessage());
                }
            }
        } else {
            mostrarAlerta("Seleção", "Nenhuma turma selecionada para exclusão.");
        }
    }

    @FXML
    private void btnVoltarOnAction(ActionEvent event) throws IOException {
        App.setRoot("TipoCadastro");
    }

    @FXML
    private void btnFiltrarOnAction(ActionEvent event) {
        carregarTurmas(txtFiltro.getText());
        txtFiltro.clear();
    }

    private void carregarTurmas(String filtro) {
        try {
            TurmaDaoJdbc dao = DaoFactory.novoTurmaDao();
            listaTurmas = dao.listar(filtro);
        } catch (Exception e) {
            System.err.println("Erro ao carregar turmas: " + e.getMessage());
            listaTurmas = new ArrayList<>();
        }

        observableListTurmas = FXCollections.observableArrayList(listaTurmas);
        tabelaCadastroTurma.setItems(observableListTurmas);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
