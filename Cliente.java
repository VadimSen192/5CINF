import java.util.ArrayList;
import java.util.List;

public class Cliente extends Thread {
    private String nome;
    private String telefono;
    private List<Moto> motoPossedute;
    private GestoreMagazzino magazzino;

    public Cliente(String nome, String telefono, GestoreMagazzino magazzino) {
        this.nome = nome;
        this.telefono = telefono;
        this.magazzino = magazzino;
        this.motoPossedute = new ArrayList<>();
    }

    public void aggiungiMotoPersonale(String targa, String modello) {
        motoPossedute.add(new Moto(targa, modello, this));
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void run() {
        try {
            for (Moto m : motoPossedute) {
                magazzino.addMoto(m);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Cliente " + nome + " interrotto.");
        }
    }
}
