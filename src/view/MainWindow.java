package view;

import model.Player;
import model.ScoreCategory;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Hauptfenster des Kniffel-Spiels.
 * Implementiert die grafische Benutzeroberflaeche mit MVP-Pattern.
 * Verwendet Java 8 und keine externen Bibliotheken.
 */
public class MainWindow extends JFrame {

    private static final int DICE_SIZE = 48;

    private final GamePresenter presenter;
    private final JLabel[] diceLabels = new JLabel[5];
    private final JTable scoreTable;
    private final ScoreTableModel scoreTableModel;

    private final JButton rollButton = new JButton("Wuerfeln");
    private final JButton restartButton = new JButton("Neues Spiel");

    // Turn-UI
    private final JPanel playerBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
    private final List<JLabel> playerBadges = new ArrayList<JLabel>();

    /**
     * Erstellt das Hauptfenster.
     * 
     * @param presenter Der GamePresenter fuer die Logik
     * @param scoreTableModel Das Tabellenmodell fuer die Punkte
     */
    public MainWindow(GamePresenter presenter, ScoreTableModel scoreTableModel) {
        super("Kniffel");
        this.presenter = presenter;
        this.scoreTableModel = scoreTableModel;
        this.scoreTable = new JTable(scoreTableModel);

        initFrame();
        initTopBar();
        initCenterTable();
        initActions();
        initialRefresh();
    }

    /* ---------- Aufbau ---------- */

    /**
     * Initialisiert das Hauptfenster.
     */
    private void initFrame() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(new Color(245, 245, 245));
    }

    /**
     * Initialisiert die obere Leiste mit Wuerfeln, Spielern und Buttons.
     */
    private void initTopBar() {
        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        // Wuerfelreihe
        JPanel dicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        for (int i = 0; i < diceLabels.length; i++) {
            JLabel lbl = new JLabel();
            lbl.setOpaque(true);
            lbl.setBackground(Color.WHITE);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            lbl.setVerticalAlignment(SwingConstants.CENTER);
            lbl.setPreferredSize(new Dimension(DICE_SIZE + 8, DICE_SIZE + 8));
            final int idx = i;
            lbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            lbl.setToolTipText("Klicken, um Wuerfel zu halten/freizugeben");
            lbl.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    if (!rollButton.isEnabled()) return; // nach Spielende ignorieren
                    presenter.onToggleHold(idx);
                    updateDice(presenter.getGame().getDiceValues());
                }
            });
            diceLabels[i] = lbl;
            dicePanel.add(lbl);
        }

        // Spieler-Badges
        buildPlayerBar();

        // Buttons
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btns.add(rollButton);
        btns.add(restartButton);

        top.add(dicePanel, BorderLayout.WEST);
        top.add(playerBar, BorderLayout.CENTER);
        top.add(btns, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);
    }

    /**
     * Baut die Spieler-Badge-Leiste auf.
     */
    private void buildPlayerBar() {
        playerBar.removeAll();
        playerBadges.clear();

        List<Player> players = presenter.getPlayers();
        for (int i = 0; i < players.size(); i++) {
            JLabel badge = new JLabel(players.get(i).getName());
            badge.setOpaque(true);
            badge.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            badge.setBackground(new Color(240, 240, 240));
            badge.setForeground(Color.DARK_GRAY);
            badge.setFont(badge.getFont().deriveFont(Font.BOLD));

            playerBadges.add(badge);
            playerBar.add(badge);
        }
        updateCurrentPlayerUI();
    }

    /**
     * Initialisiert die Punkte-Tabelle in der Mitte.
     */
    private void initCenterTable() {
        scoreTable.setRowSelectionAllowed(true);
        scoreTable.setColumnSelectionAllowed(false);
        scoreTable.setFillsViewportHeight(true);
        scoreTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scoreTable.setRowHeight(24);

        // Aktuellen Spieler farblich markieren (Spalte 1+index)
        TurnHighlightRenderer r = new TurnHighlightRenderer();
        scoreTable.setDefaultRenderer(Object.class, r);
        scoreTable.setDefaultRenderer(Integer.class, r);

        JScrollPane sp = new JScrollPane(scoreTable);
        sp.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        add(sp, BorderLayout.CENTER);
    }

    /* ---------- Aktionen ---------- */

    /**
     * Initialisiert alle Event-Handler fuer Buttons und Tabelle.
     */
    private void initActions() {
        rollButton.addActionListener(e -> {
            presenter.onRoll();
            updateDice(presenter.getGame().getDiceValues());
        });

        restartButton.addActionListener(e -> {
            presenter.onRestartGame();
            enableGameUI();
            updateDice(presenter.getGame().getDiceValues());
            refreshTable();
            updateCurrentPlayerUI();
        });

        scoreTable.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (!scoreTable.isEnabled()) return; // nach Spielende ignorieren

                int row = scoreTable.getSelectedRow();
                if (row < 0) return; // Klick im Header/außerhalb
                ScoreCategory cat = scoreTableModel.getCategoryAtRow(row);
                if (cat == null) return;

                presenter.onCategorySelected(cat);

                updateDice(presenter.getGame().getDiceValues());
                refreshTable();
                updateCurrentPlayerUI();

                // Spielende nach Buchung?
                if (presenter.isGameOver()) {
                    showWinnersAndLockUI();
                }
            }
        });
    }

    /**
     * Führt die initiale Aktualisierung der UI durch.
     */
    private void initialRefresh() {
        pack();
        setLocationByPlatform(true);
        setMinimumSize(new Dimension(800, 520));
        setVisible(true);
        updateDice(presenter.getGame().getDiceValues());
        updateCurrentPlayerUI();
    }

    /* ---------- UI-Updates ---------- */

    /**
     * Aktualisiert die Anzeige der Wuerfel.
     * 
     * @param diceValues Array mit den Wuerfelwerten
     */
    private void updateDice(int[] diceValues) {
        for (int i = 0; i < diceLabels.length; i++) {
            int v = (i < diceValues.length) ? diceValues[i] : 0;
            boolean held = presenter.isDieHeld(i);

            diceLabels[i].setIcon(new DiceIcon(v, DICE_SIZE, held));
            diceLabels[i].setBackground(held ? new Color(235, 235, 235) : Color.WHITE);
            diceLabels[i].setToolTipText(held
                    ? (v == 0 ? "gehalten (leer)" : "gehalten: " + v)
                    : (v == 0 ? "leer" : "Wert: " + v));
        }
        repaint();
    }

    /**
     * Aktualisiert die Punkte-Tabelle.
     */
    private void refreshTable() {
        ((AbstractTableModel) scoreTable.getModel()).fireTableDataChanged();
    }

    /**
     * Hebt Badge und Tabellenspalte des aktiven Spielers hervor.
     */
    private void updateCurrentPlayerUI() {
        int active = presenter.getCurrentPlayerIndex();
        for (int i = 0; i < playerBadges.size(); i++) {
            JLabel b = playerBadges.get(i);
            if (i == active) {
                b.setBackground(new Color(255, 245, 160)); // hellgelb
                b.setForeground(Color.BLACK);
                b.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(235, 200, 60)),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            } else {
                b.setBackground(new Color(240, 240, 240));
                b.setForeground(Color.DARK_GRAY);
                b.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            }
        }
        scoreTable.repaint();
    }

    /**
     * Zeigt die Gewinner an und sperrt die UI.
     */
    private void showWinnersAndLockUI() {
        // Gewinnerliste bauen
        List<Player> winners = presenter.getWinners();
        int score = presenter.getWinnerScore();

        StringBuilder sb = new StringBuilder();
        if (winners.size() == 1) {
            sb.append("Gewonnen hat: ").append(winners.get(0).getName());
        } else {
            sb.append("Unentschieden! Gewinner: ");
            for (int i = 0; i < winners.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(winners.get(i).getName());
            }
        }
        sb.append("\nPunkte: ").append(score);

        JOptionPane.showMessageDialog(this, sb.toString(), "Spiel beendet", JOptionPane.INFORMATION_MESSAGE);

        // UI sperren (Roll + Tabelle + Wuerfel)
        rollButton.setEnabled(false);
        scoreTable.setEnabled(false);
        for (JLabel lbl : diceLabels) lbl.setEnabled(false);
    }

    /**
     * Aktiviert die Spielelemente der UI.
     */
    private void enableGameUI() {
        rollButton.setEnabled(true);
        scoreTable.setEnabled(true);
        for (JLabel lbl : diceLabels) lbl.setEnabled(true);
    }

    /* ---------- Renderer ---------- */

    /**
     * Markiert die Spalte des aktiven Spielers dezent.
     */
    private class TurnHighlightRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Kategorie steht in Spalte 0, Spieler ab Spalte 1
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

    /* ---------- Convenience ---------- */

    /**
     * Factory-Methode zum Starten auf dem Event Dispatch Thread.
     * 
     * @param presenter Der GamePresenter
     * @param model Das ScoreTableModel
     */
    public static void show(GamePresenter presenter, ScoreTableModel model) {
        SwingUtilities.invokeLater(() -> new MainWindow(presenter, model));
    }
}
