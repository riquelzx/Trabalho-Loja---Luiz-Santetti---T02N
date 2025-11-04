package Produto.Fag;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        if (nome.isEmpty() || preco <= 0 || estoque < 0) {
            System.out.println("❌ Dados inválidos para o produto!");
        } else {
            this.nome = nome;
            this.preco = preco;
            this.estoque = estoque;
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void vender(int quantidade) {
        if (quantidade > 0 && quantidade <= estoque) {
            estoque -= quantidade;
        } else {
            System.out.println("❌ Estoque insuficiente!");
        }
    }

    @Override
    public String toString() {
        return nome + " - R$" + preco + " (Estoque: " + estoque + ")";
    }
}
