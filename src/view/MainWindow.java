package view;

import model.Player;
import model.ScoreCategory;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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
    private static final long serialVersionUID = 1L;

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

    private void initFrame() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(new Color(245, 245, 245));
    }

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
                    if (!rollButton.isEnabled()) return;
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

    private void initCenterTable() {
        scoreTable.setRowSelectionAllowed(true);
        scoreTable.setColumnSelectionAllowed(false);
        scoreTable.setFillsViewportHeight(true);
        scoreTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        scoreTable.setRowHeight(24);

        // Renderer für die aktive Spieler-Spalte
        TurnHighlightRenderer r = new TurnHighlightRenderer(presenter);
        scoreTable.setDefaultRenderer(Object.class, r);
        scoreTable.setDefaultRenderer(Integer.class, r);

        JScrollPane sp = new JScrollPane(scoreTable);
        sp.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        add(sp, BorderLayout.CENTER);
    }

    /* ---------- Aktionen ---------- */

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
                if (!scoreTable.isEnabled()) return;

                int row = scoreTable.getSelectedRow();
                if (row < 0) return;
                ScoreCategory cat = scoreTableModel.getCategoryAtRow(row);
                if (cat == null) return;

                presenter.onCategorySelected(cat);

                updateDice(presenter.getGame().getDiceValues());
                refreshTable();
                updateCurrentPlayerUI();

                if (presenter.isGameOver()) {
                    showWinnersAndLockUI();
                }
            }
        });
    }

    private void initialRefresh() {
        pack();
        setLocationByPlatform(true);
        setMinimumSize(new Dimension(800, 520));
        setVisible(true);
        updateDice(presenter.getGame().getDiceValues());
        updateCurrentPlayerUI();
    }

    /* ---------- UI-Updates ---------- */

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

    private void refreshTable() {
        ((AbstractTableModel) scoreTable.getModel()).fireTableDataChanged();
    }

    private void updateCurrentPlayerUI() {
        int active = presenter.getCurrentPlayerIndex();
        for (int i = 0; i < playerBadges.size(); i++) {
            JLabel b = playerBadges.get(i);
            if (i == active) {
                b.setBackground(new Color(255, 245, 160));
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

    private void showWinnersAndLockUI() {
        List<Player> winners = presenter.getWinners();
        int score = presenter.getWinnerScore();

        String message = buildWinnerMessage(winners, score);
        JOptionPane.showMessageDialog(this, message, "Spiel beendet", JOptionPane.INFORMATION_MESSAGE);

        lockUI();
    }

    private String buildWinnerMessage(List<Player> winners, int score) {
        String winnerNames = winners.size() == 1
                ? winners.get(0).getName()
                        : winners.stream()
                                 .map(Player::getName)
                                 .collect(Collectors.joining(", "));

        String prefix = winners.size() == 1 ? "Gewonnen hat: " : "Unentschieden! Gewinner: ";
        return prefix + winnerNames + "\nPunkte: " + score;
    }

    private void lockUI() {
        rollButton.setEnabled(false);
        scoreTable.setEnabled(false);
        for (JLabel lbl : diceLabels) {
            lbl.setEnabled(false);
        }
    }


    private void enableGameUI() {
        rollButton.setEnabled(true);
        scoreTable.setEnabled(true);
        for (JLabel lbl : diceLabels) lbl.setEnabled(true);
    }

    /* ---------- Convenience ---------- */

    public static void show(GamePresenter presenter, ScoreTableModel model) {
        SwingUtilities.invokeLater(() -> new MainWindow(presenter, model));
    }
}
