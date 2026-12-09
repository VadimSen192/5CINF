public class Meccanico extends Thread {
    private String nome;
    private String partitaIva;
    private String indirizzo;
    private GestoreMagazzino magazzino;
    private int motoDaRiparareTotali;

    public Meccanico(String nome, String partitaIva, String indirizzo, GestoreMagazzino magazzino, int motoDaRiparareTotali) {
        this.nome = nome;
        this.partitaIva = partitaIva;
        this.indirizzo = indirizzo;
        this.magazzino = magazzino;
        this.motoDaRiparareTotali = motoDaRiparareTotali;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < motoDaRiparareTotali; i++) {
                magazzino.riparaMoto(nome);
            }
            System.out.println("\n>>> " + nome + " ha terminato tutte le riparazioni della giornata! <<<");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Meccanico " + nome + " interrotto.");
        }
    }
}
