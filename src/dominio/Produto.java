package dominio;

public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

    // SET NOME
    public void setNome(String nome) {

        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome;
        } else {
            System.out.println("[Erro] Nome do produto invalido!");
        }
    }

    // SET PRECO
    public void setPreco(double preco) {

        if (preco >= 0 && Double.isFinite(preco)) {
            this.preco = preco;
        } else {
            System.out.println("[Erro] Preco invalido!");
        }
    }

    // SET QUANTIDADE
    public void setQuantidade(int quantidade) {

        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            System.out.println("[Erro] Quantidade invalida!");
        }
    }

    // GET NOME
    public String getNome() {
        return this.nome;
    }

    // GET PRECO
    public double getPreco() {
        return this.preco;
    }

    // GET QUANTIDADE
    public int getQuantidade() {
        return this.quantidade;
    }

    // CALCULAR VALOR DO ESTOQUE
    public double calcularValorEstoque() {

        return this.preco * this.quantidade;

    }

}







