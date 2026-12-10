import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Batteria b1 = new Batteria("NK-0420");

        Random r = new Random();

        for (int i = 0; i < 10; i++) {
            try {
                b1.aggiorna(r.nextInt(-100, 50));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            System.out.println(b1.getCarica());
        }


        //Ctrl+d: duplica linea
        try {
            System.out.println(b1.getCarica());
            b1.aggiorna(40);
            System.out.println(b1.getCarica());
            b1.aggiorna(150);
            System.out.println(b1.getCarica());
            b1.aggiorna(-5);
            System.out.println(b1.getCarica());
        } catch (IllegalArgumentException e) {
            //e.getMessage(); MEEEEH
            System.out.println(e.getMessage());
            b1.incrementTotCorrotte();
        }

        //ALT+SHIFT+ARROW
        System.out.println(b1.getLettureCorrotte());


    }
}
