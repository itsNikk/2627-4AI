public class Acquario {
    private String nome;
    private Vasca[] vasche;
    private int numVasche;

    public Acquario(String nome) {
        this.nome = nome;
        this.vasche = new Vasca[8];
        this.numVasche = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getNumVasche() {
        return numVasche;
    }

    private Vasca trovaVasca(String codice) {
        for (int i = 0; i < numVasche; i++) {
            if (vasche[i].getCodice().trim().equals(codice)) return vasche[i];
        }
        return null;
    }

    //TODO: fate overload di trovaVasca(Vasca v)

    public boolean aggiungiVasca(Vasca v) {
        if (numVasche == vasche.length) return false;
        if (trovaVasca(v.getCodice()) != null) return false;

        vasche[numVasche] = v;
        numVasche++;
        return true;
    }

    public double costoGiornalieroTotale() {
        double tot = 0;
        for (Vasca v : vasche) {
            tot += v.costoGiornaliero();
        }
        return tot;
    }

    public Vasca vascaPiuCostosa() {
        return null;
    }
}
