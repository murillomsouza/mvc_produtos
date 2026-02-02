package app.view;

import java.util.Scanner;

public class ProdutoView {
    Scanner scanner = new Scanner(System.in);

    public String solicitarNome(){
        System.out.print("Digite o nome do Produto: ");
        return scanner.nextLine();
    }

    public float solicitarPreco(){
        System.out.print("Digite o preço: ");
        return scanner.nextFloat();
    }

    public int solicitarEstoque(){
        System.out.print("Digite o estoque desse produto: ");
        return scanner.nextInt();
    }

    public void mostrarMensagem(String mensagem){
        System.out.println(mensagem);
    }

}
