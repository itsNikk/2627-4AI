public abstract class Vasca {
    protected String codice;
    protected double litri;
    private Pesce[] pesci;
    private int numPesci;

    public Vasca(String codice, double litri) {
        this.codice = codice;
        this.litri = litri;
        this.pesci = new Pesce[10];
        this.numPesci = 0;
    }

    public String getCodice() { return codice; }
    public double getLitri() { return litri; }
    public int getNumPesci() { return numPesci; }
    private boolean contieneAggressivo() { return false; }
    public boolean inserisciPesce(Pesce p) { return false; }
    public boolean rimuoviPesce(Pesce p) { return false; }
    public abstract double costoGiornaliero();
    public String descrizione() { return null; }
}
