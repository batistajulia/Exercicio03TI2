package service;

import dao.ProdutoDAO;
import model.Produto;
import spark.Request;
import spark.Response;

public class ProdutoService {
    private ProdutoDAO produtoDAO;

    public ProdutoService() {
        produtoDAO = new ProdutoDAO();
        produtoDAO.conectar(); 
    }

    public Object inserir(Request request, Response response) {
        String nome = request.queryParams("nome");
        float preco = Float.parseFloat(request.queryParams("preco"));
        int quantidade = Integer.parseInt(request.queryParams("quantidade"));

        Produto produto = new Produto(-1, nome, preco, quantidade);

        if (produtoDAO.inserir(produto)) {
            response.status(201); 
            return "Produto " + nome + " inserido com sucesso!";
        } else {
            response.status(500); 
            return "Erro ao inserir produto.";
        }
    }
}