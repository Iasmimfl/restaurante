import java.util.ArrayList;

public class Pedido {
    private int mesa;
    private ArrayList<Item> itens;

    public Pedido(int mesa) {
        this.mesa = mesa;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        itens.add(item);
        System.out.println(item.getNome() + " adicionado ao pedido da mesa " + mesa);
    }

    public void verResumo() {
        double subtotal = 0;
        System.out.println("\n===== RESUMO DO PEDIDO =====");
        System.out.println("Mesa: " + mesa);
        System.out.println("Itens:");

        for (Item item : itens) {
            System.out.println("- " + item.getNome() + " (R$ " + item.getPreco() + ")");
            subtotal += item.getPreco();
        }

        double taxa = subtotal * 0.10;
        double total = subtotal + taxa;

        System.out.println("Subtotal: R$ " + subtotal);
        System.out.println("Taxa de Serviço (10%): R$ " + taxa);
        System.out.println("TOTAL: R$ " + total);
        System.out.println("=============================\n");
    }
}

