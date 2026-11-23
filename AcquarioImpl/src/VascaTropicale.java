public class VascaTropicale extends Vasca {
    private double temperatura;

    public VascaTropicale(String codice, double litri, double temperatura) {
        super(codice, litri);
        this.temperatura = temperatura;
    }

    @Override
    public double costoGiornaliero() {
        double costoBase = 10 + 2 * getNumPesci();
        if (temperatura > 26) costoBase += 4;
        return costoBase;
    }

    @Override
    public String descrizione() {
        return null;
    }
}
