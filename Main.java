public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestoreMagazzino magazzino = new GestoreMagazzino();

        // Creazione clienti e moto
        Cliente c1 = new Cliente("Marco Rossi", "333-111222", magazzino);
        c1.aggiungiMotoPersonale("AB123CD", "Ducati Monster");
        c1.aggiungiMotoPersonale("EF456GH", "Vespa Primavera");

        Cliente c2 = new Cliente("Luca Bianchi", "333-444555", magazzino);
        c2.aggiungiMotoPersonale("IJ789KL", "Yamaha MT-07");

        Cliente c3 = new Cliente("Giulia Verdi", "333-777888", magazzino);
        c3.aggiungiMotoPersonale("MN012OP", "Honda CB500F");

        Meccanico meccanico = new Meccanico(
                "Officina Mario", 
                "IT12345678901", 
                "Via dei Motori 10", 
                magazzino, 
                4
        );

        // Avvio dei thread
        meccanico.start();
        c1.start();
        c2.start();
        c3.start();

        // Attesa del completamento di tutti i thread
        c1.join();
        c2.join();
        c3.join();
        meccanico.join();

        // Stampa dello storico finale
        System.out.println("\n=== STORICO MOTO RIPARATE ===");
        for (Moto m : magazzino.getStoricoMoto()) {
            System.out.println(" - " + m);
        }
    }
}
