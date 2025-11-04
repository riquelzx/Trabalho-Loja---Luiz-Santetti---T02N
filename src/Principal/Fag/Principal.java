package Principal.Fag;

import Produto.Fag.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();

        // Caixa inicial
        int notas50 = 5, notas20 = 5, notas10 = 5;
        double saldoCaixa = (5 * 50) + (5 * 20) + (5 * 10);

        int opcao;

        do {
            System.out.println("\n=== MENU DA LOJA ===");
            System.out.println("1 - Cadastrar Novo produto");
            System.out.println("2 - Listar Todos os produtos");
            System.out.println("3 - Realizar venda");
            System.out.println("4 - Exibir saldo do caixa");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1 -> {
                    System.out.print("Nome do produto: ");
                    String nome = sc.nextLine();

                    boolean existe = produtos.stream()
                            .anyMatch(p -> p.getNome().equalsIgnoreCase(nome));

                    if (existe) {
                        System.out.println("❌ Produto já cadastrado!");
                        break;
                    }

                    System.out.print("Preço: ");
                    double preco = sc.nextDouble();
                    System.out.print("Estoque inicial: ");
                    int estoque = sc.nextInt();

                    if (nome.isBlank() || preco <= 0 || estoque < 0) {
                        System.out.println("❌ Dados inválidos!");
                    } else {
                        produtos.add(new Produto(nome, preco, estoque));
                        System.out.println("✅ Produto cadastrado com sucesso!");
                    }
                }

                case 2 -> {
                    System.out.println("\n📦 PRODUTOS CADASTRADOS:");
                    if (produtos.isEmpty()) {
                        System.out.println("Nenhum produto cadastrado.");
                    } else {
                        produtos.forEach(System.out::println);
                    }
                }

                case 3 -> {
                    if (produtos.isEmpty()) {
                        System.out.println("❌ Nenhum produto para vender!");
                        break;
                    }

                    System.out.print("Nome do produto: ");
                    String nomeVenda = sc.nextLine();

                    Produto produto = produtos.stream()
                            .filter(p -> p.getNome().equalsIgnoreCase(nomeVenda))
                            .findFirst().orElse(null);

                    if (produto == null) {
                        System.out.println("❌ Produto não encontrado!");
                        break;
                    }

                    System.out.print("Quantidade: ");
                    int qtd = sc.nextInt();

                    if (qtd <= 0 || qtd > produto.getEstoque()) {
                        System.out.println("❌ Estoque insuficiente!");
                        break;
                    }

                    double total = produto.getPreco() * qtd;
                    System.out.printf("Total da compra: R$ %.2f%n", total);

                    System.out.print("Valor pago: ");
                    double pago = sc.nextDouble();

                    if (pago < total) {
                        System.out.println("❌ Valor insuficiente!");
                        break;
                    }

                    double troco = pago - total;
                    System.out.printf("Troco: R$ %.2f%n", troco);

                    // Troco em notas disponíveis
                    int trocoRestante = (int) troco;
                    int qtd50 = 0, qtd20 = 0, qtd10 = 0;

                    while (trocoRestante >= 50 && notas50-- > 0) {
                        trocoRestante -= 50; qtd50++;
                    }
                    while (trocoRestante >= 20 && notas20-- > 0) {
                        trocoRestante -= 20; qtd20++;
                    }
                    while (trocoRestante >= 10 && notas10-- > 0) {
                        trocoRestante -= 10; qtd10++;
                    }

                    if (trocoRestante > 0) {
                        System.out.println("❌ Notas insuficientes para o troco!");
                        notas50 += qtd50; notas20 += qtd20; notas10 += qtd10;
                    } else {
                        saldoCaixa += total;
                        produto.vender(qtd);
                        System.out.println("✅ Venda realizada com sucesso!");
                        System.out.println("Notas usadas no troco:");
                        if (qtd50 > 0) System.out.println("R$50: " + qtd50);
                        if (qtd20 > 0) System.out.println("R$20: " + qtd20);
                        if (qtd10 > 0) System.out.println("R$10: " + qtd10);
                    }
                }

                case 4 -> {
                    System.out.printf("\n💰 SALDO DO CAIXA: R$ %.2f%n", saldoCaixa);
                    System.out.printf("Notas R$50: %d | R$20: %d | R$10: %d%n", notas50, notas20, notas10);
                }

                case 5 -> System.out.println("👋 Saindo do sistema...");

                default -> System.out.println("❌ Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}
