package app;

import app.controller.ProdutoController;
import app.view.ProdutoView;

public class Main {
    public static void main(String[] args) {
        ProdutoView view = new ProdutoView();
        ProdutoController controller = new ProdutoController(view);

        controller.cadastrarProduto();
        controller.listarProdutos();
    }
}