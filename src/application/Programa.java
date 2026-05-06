package application;

import entities.Monitores;
import entities.Impressoras;
import entities.PlacasVideos;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Programa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Monitores> monitoresCadastrados = new ArrayList<>();
        List<Impressoras> impressorasCadastradas = new ArrayList<>();
        List<PlacasVideos> placasVideosCadastradas = new ArrayList<>();

        int opcao;

        do {
            exibirMenu();
            opcao = sc.nextInt();
            sc.nextLine(); // Consumir a quebra de linha

            switch (opcao) {
                case 1:
                    cadastrarMonitor(sc, monitoresCadastrados);
                    break;
                case 2:
                    cadastrarImpressora(sc, impressorasCadastradas);
                    break;
                case 3:
                    cadastrarPlacaVideo(sc, placasVideosCadastradas);
                    break;
                case 4:
                    gerenciarEstoqueMonitores(sc, monitoresCadastrados);
                    break;
                case 5:
                    gerenciarEstoqueImpressoras(sc, impressorasCadastradas);
                    break;
                case 6:
                    gerenciarEstoquePlacasVideos(sc, placasVideosCadastradas);
                    break;
                case 7:
                    alterarNomeProduto(sc, monitoresCadastrados, impressorasCadastradas, placasVideosCadastradas);
                    break;
                case 0:
                    System.out.println("Saindo do programa. Obrigado!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println("\nPressione Enter para continuar...");
            sc.nextLine(); // Espera o usuário pressionar Enter
        } while (opcao != 0);

        sc.close();
    }

    public static void exibirMenu() {
        System.out.println("\n--- MENU DE CADASTRO E GERENCIAMENTO ---");
        System.out.println("1. Cadastrar Monitor");
        System.out.println("2. Cadastrar Impressora");
        System.out.println("3. Cadastrar Placa de Vídeo");
        System.out.println("4. Gerenciar Estoque de Monitores");
        System.out.println("5. Gerenciar Estoque de Impressoras");
        System.out.println("6. Gerenciar Estoque de Placas de Vídeo");
        System.out.println("7. Alterar Nome de Produto");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarMonitor(Scanner sc, List<Monitores> monitoresCadastrados) {
        System.out.println("\n--- CADASTRO DE MONITOR ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Preço: R$");
        double preco = sc.nextDouble();
        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha
        System.out.print("Tipo de Tela (Ex: LED, LCD): ");
        String tipoTela = sc.nextLine();
        System.out.print("Tamanho em Polegadas: ");
        double tamanhoPolegadas = sc.nextDouble();
        sc.nextLine(); // Consumir a quebra de linha

        Monitores novoMonitor = new Monitores(nome, preco, quantidade, tipoTela, tamanhoPolegadas);
        monitoresCadastrados.add(novoMonitor);
        System.out.println("Monitor cadastrado com sucesso!");
        novoMonitor.imprimirInformacoes();
    }

    private static void cadastrarImpressora(Scanner sc, List<Impressoras> impressorasCadastradas) {
        System.out.println("\n--- CADASTRO DE IMPRESSORA ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Preço: R$");
        double preco = sc.nextDouble();
        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha
        System.out.print("Tipo de Impressora (Ex: Jato de Tinta, Laser): ");
        String tipoImpressora = sc.nextLine();
        System.out.print("É Colorida? (sim/não): ");
        boolean colorida = sc.nextLine().equalsIgnoreCase("sim");

        Impressoras novaImpressora = new Impressoras(nome, preco, quantidade, tipoImpressora, colorida);
        impressorasCadastradas.add(novaImpressora);
        System.out.println("Impressora cadastrada com sucesso!");
        novaImpressora.imprimirInformacoes();
    }

    private static void cadastrarPlacaVideo(Scanner sc, List<PlacasVideos> placasVideosCadastradas) {
        System.out.println("\n--- CADASTRO DE PLACA DE VÍDEO ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Preço: R$");
        double preco = sc.nextDouble();
        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha
        System.out.print("Fabricante: ");
        String fabricante = sc.nextLine();
        System.out.print("Memória (GB): ");
        int memoriaGb = sc.nextInt();
        sc.nextLine(); // Consumir a quebra de linha

        PlacasVideos novaPlacaVideo = new PlacasVideos(nome, preco, quantidade, fabricante, memoriaGb);
        placasVideosCadastradas.add(novaPlacaVideo);
        System.out.println("Placa de Vídeo cadastrada com sucesso!");
        novaPlacaVideo.imprimirInformacoes();
    }

    private static <T> void gerenciarEstoque(Scanner sc, List<T> listaProdutos, String tipoProduto) {
        if (listaProdutos.isEmpty()) {
            System.out.println("Nenhum(a) " + tipoProduto + " cadastrado(a) ainda.");
            return;
        }

        System.out.println("\n--- GERENCIAR ESTOQUE DE " + tipoProduto.toUpperCase() + "S ---");
        for (int i = 0; i < listaProdutos.size(); i++) {
            if (listaProdutos.get(i) instanceof Monitores) {
                System.out.println((i + 1) + ". " + ((Monitores) listaProdutos.get(i)).getNome() + " (Qtd: " + ((Monitores) listaProdutos.get(i)).getQuantidade() + ")");
            } else if (listaProdutos.get(i) instanceof Impressoras) {
                System.out.println((i + 1) + ". " + ((Impressoras) listaProdutos.get(i)).getNome() + " (Qtd: " + ((Impressoras) listaProdutos.get(i)).getQuantidade() + ")");
            } else if (listaProdutos.get(i) instanceof PlacasVideos) {
                System.out.println((i + 1) + ". " + ((PlacasVideos) listaProdutos.get(i)).getNome() + " (Qtd: " + ((PlacasVideos) listaProdutos.get(i)).getQuantidade() + ")");
            }
        }

        System.out.print("Digite o número do " + tipoProduto + " para gerenciar: ");
        int indice = sc.nextInt() - 1;
        sc.nextLine();

        if (indice >= 0 && indice < listaProdutos.size()) {
            System.out.println("1. Adicionar quantidade");
            System.out.println("2. Remover quantidade");
            System.out.print("Escolha uma opção: ");
            int escolha = sc.nextInt();
            sc.nextLine();

            System.out.print("Digite a quantidade: ");
            int quantidade = sc.nextInt();
            sc.nextLine();

            if (listaProdutos.get(indice) instanceof Monitores) {
                Monitores monitor = (Monitores) listaProdutos.get(indice);
                if (escolha == 1) {
                    monitor.adicionarQuantidade(quantidade);
                    System.out.println("Quantidade adicionada com sucesso!");
                } else if (escolha == 2) {
                    monitor.removerQuantidade(quantidade);
                } else {
                    System.out.println("Opção inválida.");
                }
                monitor.imprimirInformacoes();
            } else if (listaProdutos.get(indice) instanceof Impressoras) {
                Impressoras impressora = (Impressoras) listaProdutos.get(indice);
                if (escolha == 1) {
                    impressora.adicionarQuantidade(quantidade);
                    System.out.println("Quantidade adicionada com sucesso!");
                } else if (escolha == 2) {
                    impressora.removerQuantidade(quantidade);
                } else {
                    System.out.println("Opção inválida.");
                }
                impressora.imprimirInformacoes();
            } else if (listaProdutos.get(indice) instanceof PlacasVideos) {
                PlacasVideos placaVideo = (PlacasVideos) listaProdutos.get(indice);
                if (escolha == 1) {
                    placaVideo.adicionarQuantidade(quantidade);
                    System.out.println("Quantidade adicionada com sucesso!");
                } else if (escolha == 2) {
                    placaVideo.removerQuantidade(quantidade);
                } else {
                    System.out.println("Opção inválida.");
                }
                placaVideo.imprimirInformacoes();
            }
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private static void gerenciarEstoqueMonitores(Scanner sc, List<Monitores> monitoresCadastrados) {
        gerenciarEstoque(sc, monitoresCadastrados, "monitor");
    }

    private static void gerenciarEstoqueImpressoras(Scanner sc, List<Impressoras> impressorasCadastradas) {
        gerenciarEstoque(sc, impressorasCadastradas, "impressora");
    }

    private static void gerenciarEstoquePlacasVideos(Scanner sc, List<PlacasVideos> placasVideosCadastradas) {
        gerenciarEstoque(sc, placasVideosCadastradas, "placa de vídeo");
    }

    private static void alterarNomeProduto(Scanner sc, List<Monitores> monitores, List<Impressoras> impressoras, List<PlacasVideos> placasVideos) {
        System.out.println("\n--- ALTERAR NOME DE PRODUTO ---");
        System.out.println("1. Monitores");
        System.out.println("2. Impressoras");
        System.out.println("3. Placas de Vídeo");
        System.out.print("Escolha o tipo de produto para alterar o nome: ");
        int tipoProduto = sc.nextInt();
        sc.nextLine();

        switch (tipoProduto) {
            case 1:
                if (monitores.isEmpty()) {
                    System.out.println("Nenhum monitor cadastrado.");
                    return;
                }
                System.out.println("Monitores cadastrados:");
                for (int i = 0; i < monitores.size(); i++) {
                    System.out.println((i + 1) + ". " + monitores.get(i).getNome());
                }
                System.out.print("Digite o número do monitor para alterar o nome: ");
                int indiceMonitor = sc.nextInt() - 1;
                sc.nextLine();
                if (indiceMonitor >= 0 && indiceMonitor < monitores.size()) {
                    System.out.print("Digite o novo nome para '" + monitores.get(indiceMonitor).getNome() + "': ");
                    String novoNome = sc.nextLine();
                    monitores.get(indiceMonitor).setNome(novoNome);
                    System.out.println("Nome alterado com sucesso!");
                    monitores.get(indiceMonitor).imprimirInformacoes();
                } else {
                    System.out.println("Índice de monitor inválido.");
                }
                break;
            case 2:
                if (impressoras.isEmpty()) {
                    System.out.println("Nenhuma impressora cadastrada.");
                    return;
                }
                System.out.println("Impressoras cadastradas:");
                for (int i = 0; i < impressoras.size(); i++) {
                    System.out.println((i + 1) + ". " + impressoras.get(i).getNome());
                }
                System.out.print("Digite o número da impressora para alterar o nome: ");
                int indiceImpressora = sc.nextInt() - 1;
                sc.nextLine();
                if (indiceImpressora >= 0 && indiceImpressora < impressoras.size()) {
                    System.out.print("Digite o novo nome para '" + impressoras.get(indiceImpressora).getNome() + "': ");
                    String novoNome = sc.nextLine();
                    impressoras.get(indiceImpressora).setNome(novoNome);
                    System.out.println("Nome alterado com sucesso!");
                    impressoras.get(indiceImpressora).imprimirInformacoes();
                } else {
                    System.out.println("Índice de impressora inválido.");
                }
                break;
            case 3:
                if (placasVideos.isEmpty()) {
                    System.out.println("Nenhuma placa de vídeo cadastrada.");
                    return;
                }
                System.out.println("Placas de Vídeo cadastradas:");
                for (int i = 0; i < placasVideos.size(); i++) {
                    System.out.println((i + 1) + ". " + placasVideos.get(i).getNome());
                }
                System.out.print("Digite o número da placa de vídeo para alterar o nome: ");
                int indicePlacaVideo = sc.nextInt() - 1;
                sc.nextLine();
                if (indicePlacaVideo >= 0 && indicePlacaVideo < placasVideos.size()) {
                    System.out.print("Digite o novo nome para '" + placasVideos.get(indicePlacaVideo).getNome() + "': ");
                    String novoNome = sc.nextLine();
                    placasVideos.get(indicePlacaVideo).setNome(novoNome);
                    System.out.println("Nome alterado com sucesso!");
                    placasVideos.get(indicePlacaVideo).imprimirInformacoes();
                } else {
                    System.out.println("Índice de placa de vídeo inválido.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}