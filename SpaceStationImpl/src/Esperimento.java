public class Esperimento {
    private String titolo;
    private int giorniRimanenti;
    private Astronauta[] ricercatori;
    private int numRicercatori;

    public Esperimento(String titolo, int durataGiorni) {
        this.titolo = titolo;
        this.giorniRimanenti = durataGiorni;
        this.ricercatori = new Astronauta[3];
        this.numRicercatori = 0;
    }

    public String getTitolo() { return titolo; }
    public int getNumRicercatori() { return numRicercatori; }
    public boolean aggiungiRicercatore(Astronauta a) {
        if (numRicercatori == ricercatori.length) {
            return false;
        }
        for (int i = 0; i < numRicercatori; i++) {
            if (ricercatori[i] == a) {
                return false;
            }
        }
        if (!a.haPostoPerEsperimenti()) {
            return false;
        }
        ricercatori[numRicercatori] = a;
        numRicercatori++;
        a.partecipaA(this);
        return true;
    }
    public void avanzaGiorni(int n) { }
    public boolean isConcluso() { return false; }
}
