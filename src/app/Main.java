package app;

import enums.TipoMassa;
import enums.Tamanho;
import model.Pizza;

public class Main {

    public static void main(String[] args) {

        Pizza pizza1 = new Pizza(
                "Calabresa",
                40,
                20,
                TipoMassa.TRADICIONAL,
                Tamanho.MEDIA,
                8,
                true
        );

        Pizza pizza2 = new Pizza(
                "Frango com Catupiry",
                50,
                25,
                TipoMassa.FINA,
                Tamanho.GRANDE,
                12,
                false
        );

        System.out.println("=== PIZZA 1 ===");
        pizza1.exibirFicha();
        pizza1.prepararPedido();

        System.out.println("\nPreço com 2 adicionais: R$"
                + pizza1.calcularPreco(2));

        System.out.println("\n========================\n");

        System.out.println("=== PIZZA 2 ===");
        pizza2.exibirFicha();
        pizza2.prepararPedido();

        System.out.println("\nPreço com 3 adicionais: R$"
                + pizza2.calcularPreco(3));

        System.out.println("\n========================\n");

        // Comparação usando getters
        if (pizza1.calcularPreco() > pizza2.calcularPreco()) {
            System.out.println(pizza1.getNome() + " é mais cara.");
        } else {
            System.out.println(pizza2.getNome() + " é mais cara.");
        }
    }
}