public class Main {
    public static void main(String[] args) {
        Batteria b1 = new Batteria("NK-0420");

        //Ctrl+d: duplica linea
        try {
            System.out.println(b1.getCarica());
            b1.aggiorna(40);
            System.out.println(b1.getCarica());
            b1.aggiorna(150);
            System.out.println(b1.getCarica());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
