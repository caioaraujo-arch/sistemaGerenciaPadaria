
package br.ufpb.padaria;

import java.util.ArrayList;
import java.util.List;

public class SistemaPadaria implements interfaceP {

    private List<Produto> produtos;
    private List<Pedido> pedidos;

    private int proximoCodigo;
    private int proximoNumeroPedido;

    public SistemaPadaria() {
        this.produtos = new ArrayList<>();
        this.pedidos = new ArrayList<>();

        this.proximoCodigo = 1;
        this.proximoNumeroPedido = 1;
    }

    @Override
    public void cadastrarProduto(String nome, double preco, int quantEstoque)
            throws ProdutoJaExisteException {

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nome)) {
                throw new ProdutoJaExisteException(
                        "Produto já cadastrado."
                );
            }
        }

        String codigo = String.format("%03d", proximoCodigo);

        Produto novoProduto = new Produto(
                codigo, nome, preco, quantEstoque
        );

        produtos.add(novoProduto);
        proximoCodigo++;
    }

    private Produto buscarProduto(String codigoProduto) {

        for (Produto produto : produtos) {
            if (produto.getCodigo().equals(codigoProduto)) {
                return produto;
            }
        }

        return null;
    }

    @Override
    public void reabastecerEstoque(String codigoProduto, int quantAdicionar)
            throws ProdutoNaoEncontradoException {

        Produto produto = buscarProduto(codigoProduto);

        if (produto == null) {
            throw new ProdutoNaoEncontradoException(
                    "Produto não encontrado."
            );
        }

        produto.adicionarEstoque(quantAdicionar);
    }

    @Override
    public int consultarEstoque(String codigoProduto)
            throws ProdutoNaoEncontradoException {

        Produto produto = buscarProduto(codigoProduto);

        if (produto == null) {
            throw new ProdutoNaoEncontradoException(
                    "Produto não encontrado."
            );
        }

        return produto.getQuantidadeEstoque();
    }

    @Override
    public Pedido registrarPedido(String nomeCliente,
                                  String codigoProduto,
                                  int quantidade)
            throws ProdutoNaoEncontradoException,
            EstoqueInsuficienteException {

        Produto produto = buscarProduto(codigoProduto);

        if (produto == null) {
            throw new ProdutoNaoEncontradoException(
                    "Produto não encontrado."
            );
        }

        if (quantidade <= 0 ||
                quantidade > produto.getQuantidadeEstoque()) {

            throw new EstoqueInsuficienteException(
                    "Quantidade indisponível no estoque."
            );
        }

        produto.retirarEstoque(quantidade);

        double total = produto.getPreco() * quantidade;

        Pedido pedido = new Pedido(
                proximoNumeroPedido,
                nomeCliente,
                produto,
                quantidade,
                total
        );

        pedidos.add(pedido);
        proximoNumeroPedido++;

        return pedido;
    }

    @Override
    public void marcarPedidoComoEntregue(int numeroPedido)
            throws PedidoNaoEncontradoException {

        for (Pedido pedido : pedidos) {

            if (pedido.getNumeroPedido() == numeroPedido) {
                pedido.setEntregue(true);
                return;
            }
        }

        throw new PedidoNaoEncontradoException(
                "Pedido não encontrado."
        );
    }

    @Override
    public List<Pedido> pesquisarPedidosPendentes() {

        List<Pedido> pendentes = new ArrayList<>();

        for (Pedido pedido : pedidos) {
            if (!pedido.isEntregue()) {
                pendentes.add(pedido);
            }
        }

        return pendentes;
    }

    @Override
    public double calcularTotalVendas() {

        double totalVendas = 0;

        for (Pedido pedido : pedidos) {
            totalVendas += pedido.getTotal();
        }

        return totalVendas;
    }
}
