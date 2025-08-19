package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import model.Professores;
import model.dao.DaoFactory;
import model.dao.ProfessorDaoJdbc;
import start.App;

public class CadastroProfessorController implements Initializable {

    @FXML
    private TextField txtNome;
    @FXML
    private TextField txtMatricula;
    @FXML
    private TextField txtEmail;
    
    @FXML
    private TextField txtSenha;
    @FXML
    private Button btnEnviar;
    @FXML
    private Button btnLogin;
    @FXML
    private AnchorPane root;

    @Override
    public void initialize(URL url, ResourceBundle rb) {

    }


    @FXML
    private void btnEnviarOnAction(ActionEvent event) throws Exception {
        Professores prof = new Professores();
        prof.setId(Integer.parseInt(txtMatricula.getText()));
        prof.setEmail(txtEmail.getText());
        prof.setNome(txtNome.getText());
        prof.setSenha(txtSenha.getText());
        

        ProfessorDaoJdbc dao = DaoFactory.novoProfessorDao();
        dao.incluir(prof);

        App.setRoot("LoginProfessor");
    }

    @FXML
    private void btnLoginOnAction(ActionEvent event) throws Exception {
        App.setRoot("LoginProfessor");
    }
}
