/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import start.App;

/**
 * FXML Controller class
 *
 * @author diego
 */
public class TipoCadastroController implements Initializable {

    @FXML
    private AnchorPane root;
    @FXML
    private Button btnSelecaoCurso;
    @FXML
    private Button btnSelecaoTurma;
    @FXML
    private Button btnSelecaoDisciplina;
    @FXML
    private Button btnSelecaoLocal;
    @FXML
    private Button btnVoltarTipoCadastro;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void btnSelecaoCursoOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroCurso");
    }

    @FXML
    private void btnSelecaoTurmaOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroTurma");
    }

    @FXML
    private void btnSelecaoDisciplinaOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroDisciplina");
    }

    @FXML
    private void btnSelecaoLocalOnAction(ActionEvent event) throws IOException {
        App.setRoot("CadastroLocal");
    }

    @FXML
    private void btnVoltarTipoCadastroOnAction(ActionEvent event) throws IOException {
        App.setRoot("AreaAdministrador");
    }
    
}
