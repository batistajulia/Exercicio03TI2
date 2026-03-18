package app;

import static spark.Spark.*;
import service.ProdutoService;

public class Aplicacao {
    private static ProdutoService produtoService = new ProdutoService(); 

    public static void main(String[] args) {
    	
    	staticFiles.location("/public");
        port(4567); 

        post("/produto/inserir", (request, response) -> produtoService.inserir(request, response));
        
        System.out.println("Servidor Spark rodando em http://localhost:4567");
    }
}