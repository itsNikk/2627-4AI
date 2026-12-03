public class Officina {
    private Robot[] r;
    private String nome;

    public Officina(String nome) {
        this.nome = nome;
        this.r = new Robot[10];
    }

    //TODO: overload del ctor: prendiamo i robot come parametro
    public Officina(String nome, Robot[] r) {
        this.nome = nome;
        this.r = r;
    }
}
