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
import model.Local;
import model.dao.DaoFactory;
import model.dao.LocalDaoJdbc;
import start.App;

public class CadastroLocalController implements Initializable {

    @FXML private AnchorPane root;
    @FXML private VBox vboxColor;

    @FXML private TableView<Local> tabelaCadastroLocal;
    @FXML private TableColumn<Local, String> colIdLocal;
    @FXML private TableColumn<Local, String> colNomeLocal;

    @FXML private TextField txtFiltro;
    @FXML private Button btnExcluir;
    @FXML private Button btnVoltar;
    @FXML private Button btnFiltrar;

    private List<Local> listaLocais;
    private ObservableList<Local> observableListLocais;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colIdLocal.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(cellData.getValue().getId()))
        );

        colNomeLocal.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getNome())
        );

        carregarLocais("");
    }


    @FXML
    private void btnExcluirOnAction(ActionEvent event) {
        Local localSelecionado = tabelaCadastroLocal.getSelectionModel().getSelectedItem();
        if (localSelecionado != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Exclusão");
            alert.setContentText("Deseja excluir o local \"" + localSelecionado.getNome() + "\"?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    LocalDaoJdbc dao = DaoFactory.novoLocalDao();
                    dao.excluir(localSelecionado);
                    carregarLocais("");
                } catch (Exception e) {
                    mostrarAlerta("Erro", "Erro ao excluir: " + e.getMessage());
                }
            }
        } else {
            mostrarAlerta("Seleção", "Nenhum local selecionado para exclusão.");
        }
    }

    @FXML
    private void btnVoltarOnAction(ActionEvent event) throws IOException {
        App.setRoot("TipoCadastro");
    }

    @FXML
    private void btnFiltrarOnAction(ActionEvent event) {
        carregarLocais(txtFiltro.getText());
        txtFiltro.clear();
    }

    private void carregarLocais(String filtro) {
        try {
            LocalDaoJdbc dao = DaoFactory.novoLocalDao();
            listaLocais = dao.listar(filtro);
        } catch (Exception e) {
            System.err.println("Erro ao carregar locais: " + e.getMessage());
            listaLocais = new ArrayList<>();
        }

        observableListLocais = FXCollections.observableArrayList(listaLocais);
        tabelaCadastroLocal.setItems(observableListLocais);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
