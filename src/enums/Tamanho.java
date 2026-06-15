package enums;

// ENUM
public enum Tamanho {

    PEQUENA(25, 1.0),
    MEDIA(30, 1.3),
    GRANDE(40, 1.6);

    private final int diametroCm;
    private final double multiplicadorPreco;

    Tamanho(int diametroCm, double multiplicadorPreco) {
        this.diametroCm = diametroCm;
        this.multiplicadorPreco = multiplicadorPreco;
    }

    public int getDiametroCm() {
        return diametroCm;
    }

    public double getMultiplicador() {
        return multiplicadorPreco;
    }
}