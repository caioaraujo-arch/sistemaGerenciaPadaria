package br.ufpb.padaria;



public class ProdutoJaExisteException extends Exception {
    public ProdutoJaExisteException(String mensagem) {
            super(mensagem);
    }
}

