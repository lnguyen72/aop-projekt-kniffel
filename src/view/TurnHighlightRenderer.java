package view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Markiert die Spalte des aktiven Spielers dezent.
 */
public class TurnHighlightRenderer extends DefaultTableCellRenderer {

    private final GamePresenter presenter;
    private static final long serialVersionUID = 1L;


    public TurnHighlightRenderer(GamePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        int activeCol = 1 + presenter.getCurrentPlayerIndex();

        if (!isSelected) {
            if (column == activeCol) {
                c.setBackground(new Color(255, 249, 205)); // sehr helles Gelb
            } else {
                c.setBackground(Color.WHITE);
            }
        }
        return c;
    }
}
