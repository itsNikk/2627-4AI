public class VascaFredda extends Vasca {
    private double salinita;

    public VascaFredda(String codice, double litri, double salinita) {
        super(codice, litri);
        this.salinita = salinita;
    }

    @Override
    public double costoGiornaliero() {
        double costo1 = 6 + (getNumPesci() * 1.5);
        if (salinita > 30) costo1 += 3;
        return costo1;
    }
}
