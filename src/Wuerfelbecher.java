package src;
import java.util.List;
import java.util.ArrayList;

public class Wuerfelbecher {
    private List<Wuerfel> wuerfel;
    
    public Wuerfelbecher() {
        this.wuerfel = new ArrayList<>();
        // 5 Würfel erstellen
        for (int i = 0; i < 5; i++) {
            wuerfel.add(new Wuerfel());
        }
    }
    
    public void alleWuerfeln() {
        // TODO: Implementierung - Alle Würfel werfen
        for (Wuerfel w : wuerfel) {
            w.wuerfeln();
        }
    }
    
    public void einzelneWuerfeln(List<Integer> indices) {
        // TODO: Implementierung - Nur bestimmte Würfel werfen
        for (int index : indices) {
            if (index >= 0 && index < wuerfel.size()) {
                wuerfel.get(index).wuerfeln();
            }
        }
    }
    
    public List<Wuerfel> getWuerfel() {
        return wuerfel;
    }
    
    public void setWuerfel(List<Wuerfel> wuerfel) {
        this.wuerfel = wuerfel;
    }
}
