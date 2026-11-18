import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        StringBuilder storytelling = new StringBuilder();
        
        ArrayList<Thread> draghi = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            Thread t = new Thread(new D_SputaFuoco(String.valueOf(i)));
            draghi.add(t);
        }

        Thread sangiorgio = new Thread(new Cavaliere("San Giorgio", draghi.get(1)));
        sangiorgio.setName("San Giorgio");

        for (Thread t : draghi) {
            t.start();
        }
    
        String frase1 = "Tre draghi sono partiti per distruggere i villaggi.";
        System.out.println(frase1);
        storytelling.append(frase1).append(System.lineSeparator());

        sangiorgio.start();
        
        String frase2 = "Il cavaliere " + sangiorgio.getName() + " è partito per fermarli.";
        System.out.println(frase2);
        storytelling.append(frase2).append(System.lineSeparator());

        try {
            sangiorgio.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String frase3 = "Dopo la battaglia, " + sangiorgio.getName() + " ha atterrato il drago principale!";
        String frase4 = "I villaggi sono salvi e la principessa può tornare al castello.";
        
        System.out.println(frase3);
        System.out.println(frase4);
        
        storytelling.append(frase3).append(System.lineSeparator());
        storytelling.append(frase4).append(System.lineSeparator());

        WriteIntoFile salvataggio = new WriteIntoFile();
        salvataggio.ScriviDentroUnFile(storytelling.toString());
    }
}
