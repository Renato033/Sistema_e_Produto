package test;

import dominio.Produto;

public class ProdutoTest01 {

    public static void main(String[] args) {

        // Criando dois produtos
        Produto produto01 = new Produto();
        Produto produto02 = new Produto();

        // Cadastrando produto 01
        produto01.setNome("Teclado");
        produto01.setPreco(150.00);
        produto01.setQuantidade(5);

        // Cadastrando produto 02
        produto02.setNome("Mouse");
        produto02.setPreco(80.00);
        produto02.setQuantidade(10);

        // Exibindo produto 01
        System.out.println("========== PRODUTO 01 ==========");
        System.out.println("Nome: " + produto01.getNome());
        System.out.println("Preco: R$ " + produto01.getPreco());
        System.out.println("Quantidade: " + produto01.getQuantidade());

        System.out.println("Valor do estoque: R$ "
                + produto01.calcularValorEstoque());

        // Exibindo produto 02
        System.out.println("\n========== PRODUTO 02 ==========");
        System.out.println("Nome: " + produto02.getNome());
        System.out.println("Preco: R$ " + produto02.getPreco());
        System.out.println("Quantidade: " + produto02.getQuantidade());

        System.out.println("Valor do estoque: R$ "
                + produto02.calcularValorEstoque());

    }
}
