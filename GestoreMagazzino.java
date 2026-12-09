import java.util.ArrayList;
import java.util.List;

public class GestoreMagazzino {
    private Moto motoCorrente;
    private boolean libero = true;
    private List<Moto> storicoMoto = new ArrayList<>();

    public synchronized void addMoto(Moto moto) throws InterruptedException {
        while (!libero) {
            System.out.println("[MAGAZZINO OCCUPATO] " + moto.getProprietario().getNome() 
                    + " attende per consegnare " + moto.getModello());
            wait();
        }
        this.motoCorrente = moto;
        this.libero = false;
        System.out.println("[CONSEGNA] " + moto.getProprietario().getNome() 
                + " ha lasciato in riparazione: " + moto);
        notifyAll();
    }

    public synchronized void riparaMoto(String nomeMeccanico) throws InterruptedException {
        while (libero) {
            System.out.println("[OFFICINA VUOTA] " + nomeMeccanico + " attende una moto...");
            wait();
        }
        
        Moto daRiparare = this.motoCorrente;
        System.out.println("[IN LAVORAZIONE] " + nomeMeccanico + " sta riparando " + daRiparare + "...");
        
        Thread.sleep(1500);
        
        storicoMoto.add(daRiparare);
        System.out.println("[COMPLETATA] " + nomeMeccanico + " ha finito: " + daRiparare);
        
        this.motoCorrente = null;
        this.libero = true;
        notifyAll();
    }

    public synchronized List<Moto> getStoricoMoto() {
        return new ArrayList<>(storicoMoto);
    }
}
