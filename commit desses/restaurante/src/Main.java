import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Item> cardapio = new ArrayList<>();
        cardapio.add(new Item("Pizza de Calabresa", "Molho, queijo, calabresa e orégano", 35.0));
        cardapio.add(new Item("Hamburguer", "Pão, carne, queijo, alface e tomate", 20.0));
        cardapio.add(new Item("Suco Natural", "Suco de laranja 300ml", 8.0));

        System.out.print("Digite o número da mesa: ");
        int mesa = sc.nextInt();
        Pedido pedido = new Pedido(mesa);

        boolean sair = false;
        while (!sair) {
            System.out.println("\n===== MENU =====");
            System.out.println("[1] - Ver Cardápio");
            System.out.println("[2] - Adicionar Item");
            System.out.println("[3] - Ver Resumo da Conta");
            System.out.println("[4] - Sair");
            System.out.print("Digite a opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("\n==== CARDÁPIO ====");
                    for (int i = 0; i < cardapio.size(); i++) {
                        Item item = cardapio.get(i);
                        System.out.println((i + 1) + " - " + item.getNome() + " (R$ " + item.getPreco() + ")");
                    }
                    break;

                case 2:
                    System.out.print("Digite o número do item: ");
                    int escolha = sc.nextInt();
                    if (escolha >= 1 && escolha <= cardapio.size()) {
                        pedido.adicionarItem(cardapio.get(escolha - 1));
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 3:
                    pedido.verResumo();
                    break;

                case 4:
                    sair = true;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
