
package br.ufpb.padaria.padria;
import java.util.List;
public interface interfaceP {
    void cadastrarProduto(String nome,double preco,int quantEstoque)
            throws ProdutoJaExisteException;
    void reabastecerEstoque(String codigoProfuto, int quantAdicionar)
            throws ProdutoNaoENcontradoExceptions;
    int consutaEstoque(String codigoProduto)
            throws ProdutoNaoENcontradoExceptions;
    Pedido registrarPedido(String nomeCliente,String codigoProduto, int quantidade)
            throws ProdutoNaoEncontradoException, EstoqueInsuficienteException;
    void marcarPedidoComoEntregue(int numeroPedido)
            throws PedidoNaoEncontradoException;
    List<Pedido> pesquisarPedidosPendentes();


    double calcularTotalVendas();


}