package app.controller;

import app.model.Produto;
import app.view.ProdutoView;

import java.util.ArrayList;
import java.util.List;

public class ProdutoController {
    private ProdutoView view;
    private List<Produto> produtos = new ArrayList<>();

    public ProdutoController(ProdutoView view){
        this.view = view;
    }

    public void cadastrarProduto(){
        try{
            String nome = view.solicitarNome();
            float preco = view.solicitarPreco();
            int estoque = view.solicitarEstoque();

            Produto produto = new Produto(nome, preco, estoque);
            produtos.add(produto);

            view.mostrarMensagem("Produto cadastrado com sucesso");
        }catch (Exception e){
            view.mostrarMensagem("Erro: "+ e.getMessage());
        }
    }

    public void listarProdutos(){
        for(Produto u: produtos) {
            view.mostrarMensagem(
                    "Nome: " + u.getNome() + " | Preço: " + u.getPreco() + " | Estoque: " + u.getEstoque()
            );
        }
    }
}
