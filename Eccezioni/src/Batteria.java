public class Batteria {

    private int carica;
    private String codiceHovercar;
    private int lettureCorrotte;

    //ctrl+d = duplica riga
    private final int MIN_CARICA = 0;
    private final int MAX_CARICA = 100;

    public Batteria(String codiceHovercar) {
        this.codiceHovercar = codiceHovercar;
        //this.carica = 100;

        aggiorna(MAX_CARICA);
    }

    //overload ctor
    public Batteria(String codice, int caricIniziale) {
        this(codice);
        aggiorna(caricIniziale);
        //this.carica = caricIniziale;
    }

    //setCarica sotto mentite spoglie...
    public void aggiorna(int valore) {
        if (!(valore >= MIN_CARICA && valore <= MAX_CARICA)) {
            throw new IllegalArgumentException("Lettura corrotta: " + valore);
        }
        this.carica = valore;
    }

   /* public void aggiorna(int valore) {
           //!(valore >= MIN_CARICA && valore <= MAX_CARICA)
           //equivalente a (per DeMorgan)
           // valore < MIN_CARICA || valore > MAX_CARICA
        if (!(valore >= MIN_CARICA && valore <= MAX_CARICA)) {
            System.out.println("Lettura corrotta: " + valore);
            lettureCorrotte++;
            return;
        }
        this.carica = valore;
    }*/

    public int getCarica() {
        return carica;
    }
    public int getLettureCorrotte(){
        return lettureCorrotte;
    }

    public void incrementTotCorrotte() {
        lettureCorrotte++;
    }

    /*
    @Override
    public String toString() {
        return String.valueOf(getCarica());
    }*/
}