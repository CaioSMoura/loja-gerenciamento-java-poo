package entities;

public class PlacasVideos {
    private String nome;
    private double preco;
    private int quantidade;
    private String fabricante;
    private int memoriaGb;

    public PlacasVideos(String nome, double preco, int quantidade, String fabricante, int memoriaGb) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.fabricante = fabricante;
        this.memoriaGb = memoriaGb;
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getFabricante() {
        return fabricante;
    }

    public int getMemoriaGb() {
        return memoriaGb;
    }

    // Setters (para alteração de nome e quantidade)
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarQuantidade(int quantidade) {
        this.quantidade += quantidade;
    }

    public void removerQuantidade(int quantidade) {
        if (this.quantidade >= quantidade) {
            this.quantidade -= quantidade;
        } else {
            System.out.println("Quantidade insuficiente em estoque.");
        }
    }

    // Função de impressão
    public void imprimirInformacoes() {
        System.out.println("\n--- Informações da Placa de Vídeo ---");
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$" + String.format("%.2f", preco));
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Fabricante: " + fabricante);
        System.out.println("Memória (GB): " + memoriaGb);
        System.out.println("------------------------------------");
    }
}