package model;

/**
 * Enumeration aller verfuegbaren Kniffel-Kategorien.
 * Definiert die verschiedenen Bewertungsmoeglichkeiten.
 */
public enum ScoreCategory {
    EINSEN, ZWEIEN, DREIEN, VIEREN, FUENFEN, SECHSEN,
    DREIERPASCH, VIERERPASCH, FULL_HOUSE,
    KLEINE_STRASSE, GROSSE_STRASSE, KNIFFEL, CHANCE;

    /**
     * Gibt den deutschen Anzeigenamen der Kategorie zurueck.
     * 
     * @return Deutscher Name fuer die Benutzeroberflaeche
     */
    public String getDisplayName() {
        switch (this) {
            case EINSEN: return "Einser";
            case ZWEIEN: return "Zweier";
            case DREIEN: return "Dreier";
            case VIEREN: return "Vierer";
            case FUENFEN: return "Fuenfer";
            case SECHSEN: return "Sechser";
            case DREIERPASCH: return "Dreierpasch";
            case VIERERPASCH: return "Viererpasch";
            case FULL_HOUSE: return "Full House";
            case KLEINE_STRASSE: return "Kleine Strasse";
            case GROSSE_STRASSE: return "Grosse Strasse";
            case KNIFFEL: return "Kniffel";
            case CHANCE: return "Chance";
            default: return name();
        }
    }
}
