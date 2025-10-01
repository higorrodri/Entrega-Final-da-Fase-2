package pizzaria;

import excecoes.ItemNaoEncontradoException;
import excecoes.CodigoDuplicadoException; 
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaPizzaria sistema = new SistemaPizzaria(); 
        Pedido pedidoAtual = new Pedido();
        
        int opcao = 0;

        System.out.println(" BEM-VINDO À PIZZARIA DO GARGAMEL ");

       
        while (opcao != 5) { 
            System.out.println("\n MENU PRINCIPAL ");
            System.out.println("1. Mostrar Cardápio");
            System.out.println("2. Adicionar Item ao Pedido");
            System.out.println("3. Ver Pedido e Finalizar Compra");
            System.out.println("4. Adicionar Itens"); 
            System.out.println("5. Sair do Sistema"); 
            System.out.print("Escolha uma opção: ");

            try {
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcao) {
                        case 1:
                            sistema.mostrarCardapio(); 
                            break;
                        case 2:
                            adicionarItem(scanner, sistema, pedidoAtual); 
                            break;
                        case 3:
                            finalizarPedido(pedidoAtual);
                            opcao = 5; 
                            break;
                        case 4: 
                            menuAdministracao(scanner, sistema);
                            break;
                        case 5:
                            System.out.println("\nObrigado por sua preferência. Volte sempre! ");
                            break;
                        default:
                            System.out.println("Opção inválida. Escolha um número entre 1 e 5.");
                    }
                } else {
                    System.out.println("ERRO: Por favor, digite apenas números.");
                    scanner.nextLine();
                }

            } catch (InputMismatchException e) {
                System.out.println("ERRO: Entrada inválida. Tente novamente.");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
    

    private static void menuAdministracao(Scanner scanner, SistemaPizzaria sistema) {
        int opcaoAdmin = 0;
        
        while (opcaoAdmin != 3) {
            System.out.println("\n ADMIN. CARDÁPIO ");
            System.out.println("1. Adicionar Nova Pizza");
            System.out.println("2. Adicionar Nova Bebida");
            System.out.println("3. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção de administração: ");

            try {
                if (scanner.hasNextInt()) {
                    opcaoAdmin = scanner.nextInt();
                    scanner.nextLine();

                    switch (opcaoAdmin) {
                        case 1:
                            adicionarNovaPizza(scanner, sistema);
                            break;
                        case 2:
                            adicionarNovaBebida(scanner, sistema);
                            break;
                        case 3:
                            System.out.println("Voltando ao menu principal...");
                            break;
                        default:
                            System.out.println("Opção inválida.");
                    }
                } else {
                    System.out.println("ERRO: Por favor, digite apenas números.");
                    scanner.nextLine(); 
                }
            } catch (InputMismatchException e) {
                System.out.println("ERRO: Entrada inválida. Tente novamente.");
                scanner.nextLine();
            }
        }
    }

    private static void adicionarNovaPizza(Scanner scanner, SistemaPizzaria sistema) {
        try {
            System.out.println("\nADICIONAR NOVA PIZZA");
            System.out.print("Código (apenas números, Ex: 301): ");
            int codigo = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Nome/Sabor da Pizza: ");
            String nome = scanner.nextLine();
            
            System.out.print("Preço (Ex: 59,90 -> use virgula ou ponto): ");
            double preco = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Tamanho (Média, Grande, Família): ");
            String tamanho = scanner.nextLine();
            
            System.out.print("Tipo (1-TRADICIONAL, 2-ESPECIAL, 3-DOCE): ");
            int tipoOpcao = scanner.nextInt();
            scanner.nextLine();
            
            TipoPizza tipo = TipoPizza.TRADICIONAL; 
            if (tipoOpcao == 2) tipo = TipoPizza.ESPECIAL;
            else if (tipoOpcao == 3) tipo = TipoPizza.DOCE;
            
            Pizza novaPizza = new Pizza(codigo, nome, preco, tipo, tamanho);
            sistema.adicionarItem(novaPizza); 
            
            System.out.println(" PIZZA '" + nome + "' adicionada ao cardápio com sucesso!");
            
        } catch (InputMismatchException e) {
            System.out.println(" ERRO: Entrada numérica inválida (Código ou Preço). Operação cancelada.");
            scanner.nextLine(); 
        } catch (CodigoDuplicadoException e) {
            System.out.println(" ERRO: " + e.getMessage());
        }
    }

    private static void adicionarNovaBebida(Scanner scanner, SistemaPizzaria sistema) {
         try {
            System.out.println("\nADICIONAR NOVA BEBIDA");
            System.out.print("Código (apenas números, Ex: 401): ");
            int codigo = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Nome da Bebida: ");
            String nome = scanner.nextLine();
            
            System.out.print("Preço (Ex: 8,50 -> use virgula ou ponto): ");
            double preco = scanner.nextDouble();
            scanner.nextLine();
            
            System.out.print("Volume em ml (Ex: 2000): ");
            int volumeMl = scanner.nextInt();
            scanner.nextLine();

            Bebida novaBebida = new Bebida(codigo, nome, preco, volumeMl);
            sistema.adicionarItem(novaBebida); 
            
            System.out.println(" BEBIDA '" + nome + "' adicionada ao cardápio com sucesso!");
            
        } catch (InputMismatchException e) {
            System.out.println(" ERRO: Entrada numérica inválida (Código, Preço ou Volume). Operação cancelada.");
            scanner.nextLine(); 
        } catch (CodigoDuplicadoException e) {
            System.out.println(" ERRO: " + e.getMessage());
        }
    }


    private static void adicionarItem(Scanner scanner, SistemaPizzaria sistema, Pedido pedido) {
        sistema.mostrarCardapio();
        System.out.print("Digite o CÓDIGO do item que deseja (Ex: 101): ");

        try {
            int codigo = scanner.nextInt();
            scanner.nextLine(); 

            ItemCardapio item = sistema.buscarItemPorCodigo(codigo);
            pedido.adicionarItem(item);
            System.out.println(" " + item.getNome() + " adicionado com sucesso!");

        } catch (InputMismatchException e) {
            System.out.println(" ERRO: O código deve ser um número inteiro.");
            scanner.nextLine(); 
        } catch (ItemNaoEncontradoException e) {
            System.out.println(" ERRO: " + e.getMessage());
        }
    }
    
    private static void finalizarPedido(Pedido pedido) {
        pedido.exibirPedido();
        double total = pedido.calcularTotal();
        
        if (total > 0) {
            System.out.println(" PEDIDO CONFIRMADO! MUITO OBRIGADO. ");
            System.out.println("O total de R$ " + String.format("%.2f", total) );
        }
    }
}