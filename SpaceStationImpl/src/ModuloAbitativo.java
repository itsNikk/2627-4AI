public class ModuloAbitativo extends ModuloStazione {
    private double volumeAbitabile;
    private Astronauta[] occupanti;
    private int numOccupanti;

    public ModuloAbitativo(String codice, double massaTonnellate, double volumeAbitabile) {
        super(codice, massaTonnellate);
        this.volumeAbitabile = volumeAbitabile;
        this.occupanti = new Astronauta[4];
        this.numOccupanti = 0;
    }

    public int getNumOccupanti() {
        return numOccupanti;
    }

    public boolean aggiungiOccupante(Astronauta a) {
        if (numOccupanti == occupanti.length) return false;
        if (a.getAlloggio() != null) return false;

        occupanti[numOccupanti] = a;
        numOccupanti++;
        a.setAlloggio(this);
        return true;
    }

    public boolean rimuoviOccupante(Astronauta a) {
        for (int i = 0; i < numOccupanti; i++) {
            if (occupanti[i] == a) {
                for (int j = i; j < numOccupanti - 1; j++) {
                    occupanti[j] = occupanti[j + 1];
                }
                occupanti[numOccupanti - 1] = null;
                numOccupanti--;
                a.setAlloggio(null);
                return true;
            }
        }
        return false;
    }

    @Override
    public double consumoEnergetico() {
        return 3.0 + 1.5 * numOccupanti;
    }
}
