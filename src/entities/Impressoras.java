package entities;

public class Impressoras {
    private String nome;
    private double preco;
    private int quantidade;
    private String tipoImpressora; // Ex: Jato de Tinta, Laser, Multifuncional
    private boolean colorida;

    public Impressoras(String nome, double preco, int quantidade, String tipoImpressora, boolean colorida) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipoImpressora = tipoImpressora;
        this.colorida = colorida;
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

    public String getTipoImpressora() {
        return tipoImpressora;
    }

    public boolean isColorida() {
        return colorida;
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
        System.out.println("\n--- Informações da Impressora ---");
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$" + String.format("%.2f", preco));
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Tipo de Impressora: " + tipoImpressora);
        System.out.println("Colorida: " + (colorida ? "Sim" : "Não"));
        System.out.println("-------------------------------");
    }
}