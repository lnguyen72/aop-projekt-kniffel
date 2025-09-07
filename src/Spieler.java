package src;

public class Spieler {
    private String name;
    private Spielzettel spielzettel;
    private Wuerfelbecher wuerfelbecher;
    
    public Spieler(String name) {
        this.name = name;
        this.spielzettel = new Spielzettel();
        this.wuerfelbecher = new Wuerfelbecher();
    }
    
    public void wuerfeln() {
        // TODO: Implementierung
    }
    
    public void feldEintragen(Kategorie feld, int punkte) {
        // TODO: Implementierung
    }
    
    public int getPunktzahl() {
        // TODO: Implementierung
        return 0;
    }
    
    // Getter und Setter
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Spielzettel getSpielzettel() {
        return spielzettel;
    }
    
    public void setSpielzettel(Spielzettel spielzettel) {
        this.spielzettel = spielzettel;
    }
    
    public Wuerfelbecher getWuerfelbecher() {
        return wuerfelbecher;
    }
    
    public void setWuerfelbecher(Wuerfelbecher wuerfelbecher) {
        this.wuerfelbecher = wuerfelbecher;
    }
}
