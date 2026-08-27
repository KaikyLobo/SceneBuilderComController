package Controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class ProdutoController implements Initializable {

    @FXML
    private TextField campoNome;
    @FXML
    private TextField campoPreco;
    @FXML
    private TextField campoEstoque;

    @Override
    public void initialize(URL local, ResourceBundle rb) {
        campoNome.setPromptText("Digite o nome do produto");
    }

    @FXML
    private void aoSalvar() {
        String nome = campoNome.getText();
        String preco = campoPreco.getText();
        String estoque = campoEstoque.getText();
        System.out.println("Produto: " + nome + " | Preço: " + preco + " | Estoque: " + estoque);
    }
}