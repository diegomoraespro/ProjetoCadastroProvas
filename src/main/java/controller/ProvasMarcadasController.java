package controller;

import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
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
import model.Provas;
import model.dao.DaoFactory;
import model.dao.ProvaDaoJdbc;
import start.App;

public class ProvasMarcadasController implements Initializable {

    @FXML
    private TableView<Provas> tabelaProvas;

    @FXML private TableColumn<Provas, String> colCurso;
    @FXML private TableColumn<Provas, String> colTurma;
    @FXML private TableColumn<Provas, String> colDisciplina;
    @FXML private TableColumn<Provas, String> colLocal;
    @FXML private TableColumn<Provas, String> colData;
    @FXML private TableColumn<Provas, String> colHora;
    @FXML private TableColumn<Provas, String> colProfessor;

    @FXML private Button btnVoltarTable;
    @FXML private Button btnEditarTable;
    @FXML private Button btnExcluirTable;
    @FXML private TextField txtFiltro;

    private List<Provas> listaProvas;
    private ObservableList<Provas> observableListProvas;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Configura as colunas para extrair os dados corretamente
        colCurso.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDisciplina() != null && cellData.getValue().getDisciplina().getCurso() != null
                                ? cellData.getValue().getDisciplina().getCurso().getNome() : ""
                )
        );

        colTurma.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDisciplina() != null && cellData.getValue().getDisciplina().getTurma() != null
                                ? cellData.getValue().getDisciplina().getTurma().getNome() : ""
                )
        );

        colDisciplina.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDisciplina() != null
                                ? cellData.getValue().getDisciplina().getNome() : ""
                )
        );

        colLocal.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getLocal() != null
                                ? cellData.getValue().getLocal().getNome() : ""
                )
        );

        colData.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDataHora() != null
                                ? cellData.getValue().getDataHora().toLocalDate().toString() : ""
                )
        );

        colHora.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDataHora() != null
                                ? cellData.getValue().getDataHora().toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")) : ""
                )
        );

        colProfessor.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getProfessor() != null
                                ? cellData.getValue().getProfessor().getNome() : ""
                )
        );

        carregarProvas(""); // Carrega todas as provas sem filtro inicialmente
    }

    @FXML
    private void btnVoltarTableOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroProvas");
    }

    @FXML
    private void btnEditarTableOnAction(ActionEvent event) throws Exception {
        Provas provaSelecionada = tabelaProvas.getSelectionModel().getSelectedItem();
        if (provaSelecionada != null) {
            CadastroProvasController.setProvaSelecionada(provaSelecionada);
            App.setRoot("CadastroProvas");
        } else {
            mostrarAlerta("Seleção", "Nenhuma prova selecionada para editar.");
        }
    }

    @FXML
    private void btnExcluirTableOnAction(ActionEvent event) throws Exception {
        Provas provaSelecionada = tabelaProvas.getSelectionModel().getSelectedItem();
        if (provaSelecionada != null) {
            ProvaDaoJdbc dao = DaoFactory.novoProvaDao();

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Aviso");
            alert.setContentText("Confirmar exclusão de " + provaSelecionada.getDisciplina().getNome() + "?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                dao.excluir(provaSelecionada);
                carregarProvas("");
            }
        } else {
            mostrarAlerta("Seleção", "Nenhuma prova selecionada para exclusão.");
        }
    }

    @FXML
    private void btnFiltrarTableOnAction(ActionEvent event) {
        carregarProvas(txtFiltro.getText());
        txtFiltro.clear();
    }

    private void carregarProvas(String param) {
        try {
            ProvaDaoJdbc dao = DaoFactory.novoProvaDao();
            listaProvas = dao.listar(param);
        } catch (Exception e) {
            System.err.println("Erro ao carregar provas: " + e.getMessage());
            listaProvas = new ArrayList<>();
        }
        observableListProvas = FXCollections.observableArrayList(listaProvas);
        tabelaProvas.setItems(observableListProvas);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
