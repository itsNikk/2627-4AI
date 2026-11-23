public class Biologo {
    private String nome;

    public Biologo(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }
    public String controlla(Vasca v) { return null; }
    public boolean trasferisci(Pesce p, Vasca destinazione) { return false; }
}
