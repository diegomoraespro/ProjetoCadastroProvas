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
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import model.Professores;
import model.sessao.Sessao;
import model.dao.ProfessorDaoJdbc;
import start.App;


public class LoginProfessorController implements Initializable {

    @FXML
    private TextField txtMatriculaLogin;
    @FXML
    private TextField txtSenhaLogin;
    @FXML
    private Button btnEntrar;
    @FXML
    private Button btnCadastrar;
    @FXML
    private AnchorPane root;

    
 
    
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
    }    

    @FXML
   private void btnEntrarOnAction(ActionEvent event) throws IOException {
    String login = txtMatriculaLogin.getText().trim();
    String senha = txtSenhaLogin.getText().trim();

    try {
        System.out.println("Tentando login com matrícula: [" + login + "]");

        ProfessorDaoJdbc dao = new ProfessorDaoJdbc();
        Professores professorLogado = dao.buscarPorLogin(login);

        System.out.println("Professor encontrado? " + (professorLogado != null));

        if (professorLogado != null) {
            String senhaBanco = professorLogado.getSenha().trim();
            System.out.println("Senha digitada: [" + senha + "]");
            System.out.println("Senha no banco: [" + senhaBanco + "]");

            if (senhaBanco.equals(senha)) {
                // Login bem-sucedido
                Sessao.getInstance().setProfessorLogado(professorLogado);
                System.out.println("Login realizado com sucesso!");
                App.setRoot("CadastroProvas");
            } else {
                System.out.println("Senha incorreta");
            }
        } else {
            System.out.println("Professor não encontrado");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}





    @FXML
    private void btnCadastrarOnAction(ActionEvent event) {
    try {
        App.setRoot("CadastroProfessor");
    } catch (Exception e) {
        e.printStackTrace(); // Isso mostra se está dando FileNotFound ou outro erro
    }
}
   
}


