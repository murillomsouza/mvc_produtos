package app.model;

public class Produto {
    private String nome;
    private float preco;
    private int estoque;

    public Produto(String nome, float preco, int estoque){
        if(nome == null || nome.length()<3){
            throw new IllegalArgumentException(("Nome Inválido"));
        }

        if(preco <= 0 ){
            throw new IllegalArgumentException(("O preço deve ser maior que zero"));
        }

        if(estoque <= 0){
            throw new IllegalArgumentException(("O estoque não pode ser menor que zero"));
        }

        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getNome(){
        return nome;
    }

    public float getPreco(){
        return preco;
    }

    public int getEstoque(){
        return estoque;
    }
}
