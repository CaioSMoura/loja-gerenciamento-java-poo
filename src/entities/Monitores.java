package entities;

public class Monitores {
    private String nome;
    private double preco;
    private int quantidade;
    private String tipoTela; // Ex: LED, LCD, OLED
    private double tamanhoPolegadas;

    public Monitores(String nome, double preco, int quantidade, String tipoTela, double tamanhoPolegadas) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipoTela = tipoTela;
        this.tamanhoPolegadas = tamanhoPolegadas;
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

    public String getTipoTela() {
        return tipoTela;
    }

    public double getTamanhoPolegadas() {
        return tamanhoPolegadas;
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
        System.out.println("\n--- Informações do Monitor ---");
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$" + String.format("%.2f", preco));
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("Tipo de Tela: " + tipoTela);
        System.out.println("Tamanho (Polegadas): " + tamanhoPolegadas);
        System.out.println("----------------------------");
    }
}
