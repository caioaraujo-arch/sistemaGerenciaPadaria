package br.ufpb.padaria;

public class pedido {

    private int numeroPedido;
    private String nomeCliente;
    private Produto produto;
    private int quantidade;
    private double total;
    private boolean entregue;

    public Pedido(int numeroPedido, String nomeCliente,
                  Produto produto, int quantidade, double total) {

        this.numeroPedido = numeroPedido;
        this.nomeCliente = nomeCliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.total = total;
        this.entregue = false;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getTotal() {
        return total;
    }

    public boolean isEntregue() {
        return entregue;
    }

    public void setEntregue(boolean entregue) {
        this.entregue = entregue;
    }

    @Override
    public String toString() {
        return "Pedido " + numeroPedido +
                "Produto: " + produto.getNome() +
                "Quantidade: " + quantidade +
                "Cliente: " + nomeCliente +
                "Total: R$ " + total +
                "Entregue: " + entregue;
    }
}
