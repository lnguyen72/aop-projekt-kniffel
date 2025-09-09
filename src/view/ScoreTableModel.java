package view;

import model.Player;
import model.ScoreCategory;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ScoreTableModel extends AbstractTableModel {
    private final List<Player> players;
    private final ScoreCategory[] categories = ScoreCategory.values();

    public ScoreTableModel(List<Player> players) {
        this.players = players;
    }

    @Override
    public int getRowCount() {
        return categories.length;
    }

    @Override
    public int getColumnCount() {
        return players.size() + 1; // +1 für Kategorie-Namen
    }

    @Override
    public String getColumnName(int column) {
        if (column == 0) return "Kategorie";
        return players.get(column - 1).getName();
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ScoreCategory category = categories[rowIndex];
        if (columnIndex == 0) {
            return category.name();
        }
        Player player = players.get(columnIndex - 1);
        return player.getScoreSheet().getScore(category);
    }

    public ScoreCategory getCategoryAtRow(int rowIndex) {
        return categories[rowIndex];
    }

    public Player getPlayerAtColumn(int columnIndex) {
        if (columnIndex == 0) return null;
        return players.get(columnIndex - 1);
    }
}
