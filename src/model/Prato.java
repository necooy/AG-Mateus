package model;

import enums.TipoMassa;
import enums.Tamanho;

// CLASSE ABSTRATA
public abstract class Prato {

    private String nome;
    private double precoBase;
    private int tempoPreparoMin;

    // ENUMS como atributos
    private TipoMassa tipoMassa;
    private Tamanho tamanho;

    public Prato(String nome, double precoBase, int tempoPreparoMin,
                 TipoMassa tipoMassa, Tamanho tamanho) {

        this.nome = nome;
        this.precoBase = precoBase;
        this.tempoPreparoMin = tempoPreparoMin;
        this.tipoMassa = tipoMassa;
        this.tamanho = tamanho;
    }

    // Método abstrato
    public abstract void prepararPedido();

    // Método concreto
    public double calcularPreco() {
        return precoBase * tamanho.getMultiplicador();
    }

    // Método concreto
    public void exibirFicha() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço Base: R$" + precoBase);
        System.out.println("Tempo de Preparo: " + tempoPreparoMin + " min");
        System.out.println("Tipo de Massa: " + tipoMassa);
        System.out.println("Tamanho: " + tamanho);
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public int getTempoPreparoMin() {
        return tempoPreparoMin;
    }

    public TipoMassa getTipoMassa() {
        return tipoMassa;
    }

    public Tamanho getTamanho() {
        return tamanho;
    }
}