public class Main {
    public static void main(String[] args) {
        Robot[] r = {new RoboSaldatore(), new RobotVerniciatore()};
        Officina officina1 = new Officina("O1");
        Officina officina2 = new Officina("O2", r);
    }
}
