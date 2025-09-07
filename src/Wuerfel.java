package src;
import java.util.Random;

public class Wuerfel {
    private int wert;
    private Random random;
    
    public Wuerfel() {
        this.random = new Random();
        this.wert = 1; // Standardwert
    }
    
    public void wuerfeln() {
        // TODO: Implementierung - Zufälligen Wert zwischen 1 und 6 generieren
        this.wert = random.nextInt(6) + 1;
    }
    
    public void setWert(int v) {
        // Für Debug-Modus
        this.wert = v;
    }
    
    public int getWert() {
        return wert;
    }
}
