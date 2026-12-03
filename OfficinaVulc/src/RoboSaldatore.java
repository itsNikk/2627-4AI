public class RoboSaldatore extends Robot {
    private int x;

    public RoboSaldatore(String matricola, int ore, int x) {
        //Passando gli attirbuti
        super(matricola, ore);
        this.x = x;
    }
}
