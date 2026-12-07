package br.ufpb.padaria;

public class PedidoNaoEncontradoException extends Exception {
    public PedidoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
