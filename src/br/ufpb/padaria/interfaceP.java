
package br.ufpb.padaria;
import java.util.List;
public interface interfaceP {
    void cadastrarProduto(String nome,double preco,int quantEstoque)
            throws ProdutoJaExisteException;
    void reabastecerEstoque(String codigoProduto, int quantAdicionar)
            throws ProdutoNaoEncontradoExceptions;
    int consultarEstoque(String codigoProduto)
            throws ProdutoNaoEncontradoExceptions;
    Pedido registrarPedido(String nomeCliente,String codigoProduto, int quantidade)
            throws ProdutoNaoEncontradoException, EstoqueInsuficienteException;
    void marcarPedidoComoEntregue(int numeroPedido)
            throws PedidoNaoEncontradoException;
    List<Pedido> pesquisarPedidosPendentes();


    double calcularTotalVendas();


}