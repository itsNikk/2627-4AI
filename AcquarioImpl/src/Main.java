public class Main {
    public static void main(String[] args) {
        Acquario acquario = new Acquario("Acquario");
        Vasca v = new VascaTropicale("T1", 2000, 26);
        Vasca t2 = new VascaTropicale("T2", 600, 28);
        Vasca f1 = new VascaFredda("F1", 1500, 35);
        acquario.aggiungiVasca(v);
        acquario.aggiungiVasca(f1);
    }
}
