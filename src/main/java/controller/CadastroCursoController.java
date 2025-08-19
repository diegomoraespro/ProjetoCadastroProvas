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
import model.Curso;
import model.Provas;
import model.dao.DaoFactory;
import model.dao.CursoDaoJdbc;
import start.App;

public class CadastroCursoController implements Initializable {

    @FXML private AnchorPane root;
    @FXML private VBox vboxColor;

    @FXML private TableView<Curso> tabelaCadastroCurso;
    @FXML private TableColumn<Curso, String> colIdCurso;
    @FXML private TableColumn<Curso, String> colNomeCurso;

    @FXML private TextField txtFiltro;
    @FXML private Button btnExcluir;
    @FXML private Button btnVoltar;
    @FXML private Button btnFiltrar;



    private List<Curso> listaCursos;
    private ObservableList<Curso> observableListCursos;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colIdCurso.setCellValueFactory(cellData ->
                new SimpleStringProperty(String.valueOf(cellData.getValue().getId()))
        );

        colNomeCurso.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getNome())
        );

        carregarCursos("");
    }




    @FXML
    private void btnExcluirOnAction(ActionEvent event) {
        Curso cursoSelecionado = tabelaCadastroCurso.getSelectionModel().getSelectedItem();
        if (cursoSelecionado != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmar Exclusão");
            alert.setContentText("Deseja excluir o curso \"" + cursoSelecionado.getNome() + "\"?");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                try {
                    CursoDaoJdbc dao = DaoFactory.novoCursoDao();
                    dao.excluir(cursoSelecionado);
                    carregarCursos("");
                } catch (Exception e) {
                    mostrarAlerta("Erro", "Erro ao excluir: " + e.getMessage());
                }
            }
        } else {
            mostrarAlerta("Seleção", "Nenhum curso selecionado para exclusão.");
        }
    }

    @FXML
    private void btnVoltarOnAction(ActionEvent event) throws IOException {
        App.setRoot("TipoCadastro");
    }

    @FXML
    private void btnFiltrarOnAction(ActionEvent event) {
        carregarCursos(txtFiltro.getText());
        txtFiltro.clear();
    }

    private void carregarCursos(String filtro) {
        try {
            CursoDaoJdbc dao = DaoFactory.novoCursoDao();
            listaCursos = dao.listar(filtro);
        } catch (Exception e) {
            System.err.println("Erro ao carregar cursos: " + e.getMessage());
            listaCursos = new ArrayList<>();
        }

        observableListCursos = FXCollections.observableArrayList(listaCursos);
        tabelaCadastroCurso.setItems(observableListCursos);
    }

    private void mostrarAlerta(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
