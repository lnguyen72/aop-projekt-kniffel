package src;
import java.util.List;
import java.util.ArrayList;

public class Spiel {
    private List<Spieler> spielerListe;
    private Spieler aktuellerSpieler;
    private int runde;
    private int maxRunden;
    
    public Spiel() {
        this.spielerListe = new ArrayList<>();
        this.runde = 0;
        this.maxRunden = 13; // Standard für Kniffel
    }
    
    public void starten() {
        // TODO: Implementierung
    }
    
    public void naechsterSpieler() {
        // TODO: Implementierung
    }
    
    public boolean istBeendet() {
        // TODO: Implementierung
        return false;
    }
    
    // Getter und Setter
    public List<Spieler> getSpielerListe() {
        return spielerListe;
    }
    
    public void setSpielerListe(List<Spieler> spielerListe) {
        this.spielerListe = spielerListe;
    }
    
    public Spieler getAktuellerSpieler() {
        return aktuellerSpieler;
    }
    
    public void setAktuellerSpieler(Spieler aktuellerSpieler) {
        this.aktuellerSpieler = aktuellerSpieler;
    }
    
    public int getRunde() {
        return runde;
    }
    
    public void setRunde(int runde) {
        this.runde = runde;
    }
    
    public int getMaxRunden() {
        return maxRunden;
    }
    
    public void setMaxRunden(int maxRunden) {
        this.maxRunden = maxRunden;
    }
}
