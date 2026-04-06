package br.com.fortnite;

import br.com.fortnite.cosmeticos.Loja;
import br.com.fortnite.enums.Arma;
import br.com.fortnite.enums.LocalDeQueda;
import br.com.fortnite.enums.RaridadeArma;
import br.com.fortnite.exceptions.ConstruirException;
import br.com.fortnite.personagem.Inimigo;
import br.com.fortnite.personagem.Jogador;

import java.util.Random;
import java.util.Scanner;

public class MenuPrincipal {
    private Jogador jogador;
    private Loja loja;

    public MenuPrincipal() {
        jogador = new Jogador();
        loja = new Loja();
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Ir para Vestiário");
            System.out.println("2 - Ir para Loja");
            System.out.println("3 - Entrar no Jogo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1:
                    abrirVestiario(scanner);
                    break;
                case 2:
                    abrirLoja(scanner);
                    break;
                case 3:
                    iniciarPartida(scanner);
                    break;
                case 0:
                    System.out.println("Saindo do jogo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }

    private void abrirVestiario(Scanner scanner) {
        System.out.println("\n===== VESTIÁRIO =====");
        jogador.getVestiario().mostrarItens();
        jogador.getVestiario().mostrarEquipados();

        System.out.println("Digite o nome do item que deseja equipar (ou ENTER para voltar): ");
        String item = scanner.nextLine();
        if (!item.isEmpty()) {
            try {
                jogador.getVestiario().equiparSkin(item);
            } catch (Exception e1) {
                try {
                    jogador.getVestiario().equiparMochila(item);
                } catch (Exception e2) {
                    try {
                        jogador.getVestiario().equiparPicareta(item);
                    } catch (Exception e3) {
                        try {
                            jogador.getVestiario().equiparGlider(item);
                        } catch (Exception e4) {
                            try {
                                jogador.getVestiario().equiparRastro(item);
                            } catch (Exception e5) {
                                System.out.println("Item não encontrado em nenhuma categoria!");
                            }
                        }
                    }
                }
            }
        }
    }

    private void abrirLoja(Scanner scanner) {
        System.out.println("\n===== LOJA =====");
        loja.mostrarItens();
        System.out.println("Digite o nome do item que deseja comprar (ou ENTER para voltar): ");
        String item = scanner.nextLine();
        if (!item.isEmpty()) {
            try {
                loja.comprarSkin(jogador, item);
            } catch (Exception e1) {
                try {
                    loja.comprarMochila(jogador, item);
                } catch (Exception e2) {
                    try {
                        loja.comprarPicareta(jogador, item);
                    } catch (Exception e3) {
                        try {
                            loja.comprarGlider(jogador, item);
                        } catch (Exception e4) {
                            try {
                                loja.comprarRastro(jogador, item);
                            } catch (Exception e5) {
                                System.out.println("Item não encontrado na loja!");
                            }
                        }
                    }
                }
            }
        }
    }

    private void iniciarPartida(Scanner scanner) {
        System.out.println("\n===== PARTIDA =====");
        System.out.println("\n====================================================");
        System.out.println("                       _________                     ");
        System.out.println("                    .-'         `-.                  ");
        System.out.println("                   /               \\                ");
        System.out.println("                  |                 |                ");
        System.out.println("                   \\               /                 ");
        System.out.println("                    `-._________.-'                  ");
        System.out.println("                         ||||                        ");
        System.out.println("                         ||||                        ");
        System.out.println("                         ||||                        ");
        System.out.println("                 ________||||________                ");
        System.out.println("                /                     \\              ");
        System.out.println("   ____________/   ÔNIBUS DE BATALHA   \\___________  ");
        System.out.println("  |   ______   ______   ______   ______   ______   | ");
        System.out.println("  |  |      | |      | |      | |      | |      |  | ");
        System.out.println("  |  |      | |      | |      | |      | |      |  | ");
        System.out.println("  |  |______| |______| |______| |______| |______|  | ");
        System.out.println("  |                                                |  ");
        System.out.println("  |             FORTNITE - VITÓRIA ROYALE          |  ");
        System.out.println("  |________________________________________________|  ");
        System.out.println("        O O O O O O O O O O O O O O O O O O O       ");
        System.out.println("====================================================");
        System.out.println("Escolha o local de queda:");

        int i = 1;
        for (LocalDeQueda local : LocalDeQueda.values()) {
            System.out.println(i + " - " + local);
            i++;
        }

        System.out.print("Digite o número do local: ");
        int escolha;
        try {
            escolha = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida!");
            return;
        }

        if (escolha < 1 || escolha > LocalDeQueda.values().length) {
            System.out.println("Número inválido!");
            return;
        }

        LocalDeQueda local = LocalDeQueda.values()[escolha - 1];
        System.out.println("Jogador escolheu cair em: " + local);

        Random random = new Random();

        // Loop para enfrentar 3 inimigos
        for (int inimigoNum = 1; inimigoNum <= 3; inimigoNum++) {
            if (!jogador.estaVivo()) {
                System.out.println("\n💀 Jogador foi derrotado!");
                return;
            }

            System.out.println("\nInimigo " + inimigoNum + " apareceu!");
            Inimigo inimigo = new Inimigo();

            // Sorteia arma e raridade para o inimigo
            Arma armaAleatoria = Arma.values()[random.nextInt(Arma.values().length)];
            RaridadeArma raridadeInimigo = RaridadeArma.gerarAleatoria();

            inimigo.getInventario().add(armaAleatoria);
            inimigo.trocarArma(armaAleatoria);

            // Mostra as armas iniciais do confronto com raridade
            System.out.println("Jogador está equipado com: "
                    + jogador.getArmaAtual() + " (" + jogador.getArmaAtual().getRaridade() + ")");
            System.out.println("Inimigo está equipado com: "
                    + inimigo.getArmaAtual() + " (" + raridadeInimigo + ")");

            int distancia = random.nextInt(50) + 10;

            while (jogador.estaVivo() && inimigo.estaVivo()) {
                System.out.println("\n===== MENU DE AÇÕES =====");
                System.out.println("Distância atual: " + distancia + " metros");
                System.out.println("1 - Atacar");
                System.out.println("2 - Defender (Parede)");
                System.out.println("3 - Construir Escada (aproximar)");
                System.out.println("4 - Se Afastar");
                System.out.println("5 - Beber Escudo (+50)");
                System.out.println("6 - Curar Vida (+50)");
                System.out.println("7 - Trocar Arma");
                System.out.print("Escolha sua ação: ");

                int acao;
                try {
                    acao = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Entrada inválida!");
                    continue;
                }

                switch (acao) {
                    case 1:
                        jogador.atacar(inimigo, distancia);
                        break;
                    case 2:
                        jogador.defender();
                        break;
                    case 3:
                        try {
                            jogador.construirEscada();
                            distancia = Math.max(distancia - 10, 1);
                        } catch (ConstruirException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 4:
                        jogador.seAfastar();
                        distancia += 10;
                        break;
                    case 5:
                        jogador.beberEscudo(50);
                        break;
                    case 6:
                        jogador.curarVida(50);
                        break;
                    case 7:
                        if (!jogador.getInventario().isEmpty()) {
                            System.out.println("Escolha uma arma do inventário: " + jogador.getInventario());
                            String armaEscolhida = scanner.nextLine();
                            Arma novaArma = null;
                            for (Arma a : Arma.values()) {
                                if (a.name().equalsIgnoreCase(armaEscolhida)) {
                                    novaArma = a;
                                    break;
                                }
                            }
                            if (novaArma != null) {
                                jogador.trocarArma(novaArma);
                                System.out.println("Jogador trocou para: "
                                        + novaArma + " (" + novaArma.getRaridade() + ")");
                            } else {
                                System.out.println("Arma inválida!");
                            }
                        } else {
                            System.out.println("Inventário vazio!");
                        }
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }

                if (inimigo.estaVivo()) {
                    inimigo.atacar(jogador, distancia);
                }
            }

            if (jogador.estaVivo()) {
                System.out.println("\nJogador derrotou o inimigo " + inimigoNum + "!");
                jogador.getInventario().add(inimigo.getArmaAtual()); // pega a arma do inimigo
            } else {
                System.out.println("\nJogador foi derrotado pelo inimigo " + inimigoNum + "!");
                return;
            }
        }

        if (jogador.estaVivo()) {
            System.out.println("\nVitória Royale!");
        }
    }

    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
    }
}