package src;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Spielzettel {
    private Map<Kategorie, Integer> felder;
    
    public Spielzettel() {
        this.felder = new HashMap<>();
        // Alle Kategorien mit 0 initialisieren
        for (Kategorie kategorie : Kategorie.values()) {
            felder.put(kategorie, 0);
        }
    }
    
    public boolean eintragen(Kategorie kategorie, List<Wuerfel> wurf) {
        // TODO: Implementierung - Berechnung der Punkte basierend auf Wurf
        return false;
    }
    
    public boolean istVollstaendig() {
        // TODO: Implementierung - Prüfen ob alle Felder ausgefüllt sind
        return false;
    }
    
    public int getGesamtpunkte() {
        // TODO: Implementierung - Summe aller Punkte
        return 0;
    }
    
    // Getter und Setter
    public Map<Kategorie, Integer> getFelder() {
        return felder;
    }
    
    public void setFelder(Map<Kategorie, Integer> felder) {
        this.felder = felder;
    }
}
