package view;

import model.Player;
import model.ScoreCategory;

import javax.swing.table.AbstractTableModel;
import java.util.List;

/**
 * Tabellenmodell fuer die Anzeige der Punkte.
 * Verwaltet die Darstellung der Spieler und Kategorien in einer Tabelle.
 */
public class ScoreTableModel extends AbstractTableModel {
    private final List<Player> players;
    private final ScoreCategory[] categories = ScoreCategory.values();
    private static final long serialVersionUID = 1L;


    /**
     * Erstellt ein neues ScoreTableModel.
     * 
     * @param players Liste der Spieler
     */
    public ScoreTableModel(List<Player> players) {
        this.players = players;
    }

    @Override
    public int getRowCount() {
        return categories.length;
    }

    @Override
    public int getColumnCount() {
        return 1 + players.size();
    }

    @Override
    public String getColumnName(int column) {
        if (column == 0) return "Kategorie";
        return players.get(column - 1).getName();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (rowIndex < 0 || rowIndex >= categories.length) return null;
        ScoreCategory category = categories[rowIndex];
        if (columnIndex == 0) {
            return category.getDisplayName();
        }
        Player player = players.get(columnIndex - 1);
        Integer score = player.getScoreSheet().getScore(category);
        return score == null ? "" : score;
    }

    /**
     * Gibt die Kategorie fuer eine bestimmte Zeile zurueck.
     * 
     * @param row Zeilenindex
     * @return Kategorie oder null bei ungueltigem Index
     */
    public ScoreCategory getCategoryAtRow(int row) {
        if (row < 0 || row >= categories.length) {
            return null; // verhindert ArrayIndexOutOfBounds(-1)
        }
        return categories[row];
    }

    /**
     * Gibt den Spieler fuer eine bestimmte Spalte zurueck.
     * 
     * @param columnIndex Spaltenindex
     * @return Spieler oder null fuer die Kategorie-Spalte
     */
    public Player getPlayerAtColumn(int columnIndex) {
        if (columnIndex == 0) return null;
        return players.get(columnIndex - 1);
    }
}
