package model;

import enums.TipoMassa;
import enums.Tamanho;

// HERANÇA
public class Pizza extends Prato {

    private int qtdFatias;
    private boolean possuiBorda;

    public Pizza(String nome, double precoBase, int tempoPreparoMin,
                 TipoMassa tipoMassa, Tamanho tamanho,
                 int qtdFatias, boolean possuiBorda) {

        super(nome, precoBase, tempoPreparoMin, tipoMassa, tamanho);

        this.qtdFatias = qtdFatias;
        this.possuiBorda = possuiBorda;
    }

    // OVERRIDE
    @Override
    public void prepararPedido() {
        System.out.println("Preparando pizza " + getNome() + "...");
    }

    // OVERRIDE
    @Override
    public double calcularPreco() {

        double preco = super.calcularPreco();

        if (possuiBorda) {
            preco += 8.00;
        }

        return preco;
    }

    // OVERLOAD
    public double calcularPreco(int qtdAdicionais) {
        return calcularPreco() + (qtdAdicionais * 5.0);
    }

    // OVERRIDE
    @Override
    public void exibirFicha() {

        super.exibirFicha();

        System.out.println("Quantidade de Fatias: " + qtdFatias);
        System.out.println("Possui Borda: " + possuiBorda);
        System.out.println("Preço Final: R$" + calcularPreco());
    }

    public int getQtdFatias() {
        return qtdFatias;
    }

    public boolean isPossuiBorda() {
        return possuiBorda;
    }
}