package src;
public class KniffelSpiel {
    public static void main(String[] args) {
        // TODO: Hauptprogramm implementieren
        System.out.println("Kniffel Spiel gestartet!");
        
        // Beispiel für die Verwendung der Klassen
        Spiel spiel = new Spiel();
        Spieler spieler1 = new Spieler("Spieler 1");
        Spieler spieler2 = new Spieler("Spieler 2");
        
        // Spieler zum Spiel hinzufügen
        spiel.getSpielerListe().add(spieler1);
        spiel.getSpielerListe().add(spieler2);
        
        System.out.println("Spiel mit " + spiel.getSpielerListe().size() + " Spielern erstellt.");
    }
}
