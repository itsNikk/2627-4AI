import javax.print.attribute.standard.PresentationDirection;

public class Main {

    private static String esito(boolean ok) {
        /*if (ok) {
            return "riuscito";
        }
        return "rifiutato";
        */
        return ok ? "riuscito" : "rifutato";
    }

    private static String nomeAlloggio(Astronauta a) {
       /* if (a.getAlloggio() == null) {
            return "nessuno";
        }
        return a.getAlloggio().getCodice();*/
        return a.getAlloggio() == null ? "nessuno" : a.getAlloggio().getCodice();
    }

    public static void main(String[] args) {
        ModuloAbitativo a1 = new ModuloAbitativo("A1", 50, 25);
        ModuloAbitativo a2 = new ModuloAbitativo("A2", 52, 23);

        Astronauta astronauta = new Astronauta("adam", "medico");

        //this...
        System.out.println("A2 add astronauta: " + esito(a2.aggiungiOccupante(astronauta)));
        System.out.println("A2 add astronauta: " + esito(a2.aggiungiOccupante(astronauta)));

    }
}
