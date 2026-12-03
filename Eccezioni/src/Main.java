public class Main {
    public static void main(String[] args) {
        Batteria b2 = new Batteria("NK-0410", 152);
        Batteria b1 = new Batteria("NK-0420");

        System.out.println(b1.getCarica());
        System.out.println(b2.getCarica());

        b1.aggiorna(1650);
        b2.aggiorna(1650);
        System.out.println(b1.getCarica());


    }
}
