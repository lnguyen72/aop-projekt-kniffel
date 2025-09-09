package view;

import model.Player;
import model.ScoreCategory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainWindow extends JFrame implements GameView {

    private final JLabel currentPlayerLabel = new JLabel("Aktueller Spieler: ");
    private final JButton rollButton = new JButton("Würfeln");
    private final JButton restartButton = new JButton("Neues Spiel");
    private final JLabel[] diceLabels = new JLabel[5];

    private JTable scoreTable;
    private ScoreTableModel scoreTableModel;

    private GamePresenter presenter;

    public MainWindow() {
        setTitle("Kniffel");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // 🌟 TopPanel: aktueller Spieler + Würfel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        currentPlayerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        currentPlayerLabel.setAlignmentX(CENTER_ALIGNMENT);
        topPanel.add(currentPlayerLabel);

        // 🎲 Würfelanzeige
        JPanel dicePanel = new JPanel();
        for (int i = 0; i < diceLabels.length; i++) {
            final int index = i;
            diceLabels[i] = new JLabel("[ ]", SwingConstants.CENTER);
            diceLabels[i].setFont(new Font("SansSerif", Font.PLAIN, 32));
            diceLabels[i].setOpaque(true);
            diceLabels[i].setBackground(Color.WHITE);

            diceLabels[i].addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (presenter != null) {
                        presenter.onToggleHoldDie(index);
                    }
                }
            });
            dicePanel.add(diceLabels[i]);
        }
        topPanel.add(dicePanel);
        add(topPanel, BorderLayout.NORTH);

        // ⚙️ BottomPanel: Roll-Button + Restart-Button
        JPanel bottomPanel = new JPanel(new BorderLayout());

        rollButton.addActionListener(e -> {
            if (presenter != null) presenter.onRollDice();
        });
        bottomPanel.add(rollButton, BorderLayout.WEST);

        restartButton.addActionListener(e -> {
            if (presenter != null) presenter.onRestartGame();
        });
        bottomPanel.add(restartButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ⭐ Tabelle initialisieren
    public void initScoreTable(List<Player> players) {
        scoreTableModel = new ScoreTableModel(players);
        scoreTable = new JTable(scoreTableModel);
        scoreTable.setFillsViewportHeight(true);
        scoreTable.setRowHeight(30);

        // 🔹 Linien aktivieren
        scoreTable.setShowGrid(true);
        scoreTable.setGridColor(Color.GRAY);

        // 🎯 Custom Renderer für Zebra-Streifen + Highlight aktueller Spieler
        scoreTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table,
                                                           Object value,
                                                           boolean isSelected,
                                                           boolean hasFocus,
                                                           int row,
                                                           int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(230, 230, 230));
                }

                // Highlight aktuelle Spieler-Spalte
                if (presenter != null) {
                    Player current = presenter.getGame().getCurrentPlayer();
                    if (scoreTableModel.getPlayerAtColumn(column) == current) {
                        c.setBackground(new Color(200, 255, 200));
                    }
                }

                return c;
            }
        });

        // 🎯 MouseListener für Kategorieauswahl
        scoreTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                int row = scoreTable.rowAtPoint(evt.getPoint());
                int col = scoreTable.columnAtPoint(evt.getPoint());

                if (presenter == null) return;
                Player current = presenter.getGame().getCurrentPlayer();

                // Nur Klick auf aktuelle Spieler-Spalte erlaubt
                if (scoreTableModel.getPlayerAtColumn(col) == current) {
                    ScoreCategory category = scoreTableModel.getCategoryAtRow(row);
                    presenter.onCategorySelected(category);
                }
            }
        });

        add(new JScrollPane(scoreTable), BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    @Override
    public void updateDice(int[] diceValues) {
        for (int i = 0; i < diceLabels.length; i++) {
            diceLabels[i].setText("[" + diceValues[i] + "]");
            if (presenter != null && presenter.isDieHeld(i)) {
                diceLabels[i].setBackground(Color.LIGHT_GRAY);
            } else {
                diceLabels[i].setBackground(i % 2 == 0 ? Color.WHITE : new Color(230, 230, 230));
            }
        }
    }

    @Override
    public void updateScores() {
        if (scoreTableModel != null) {
            scoreTableModel.fireTableDataChanged();
        }
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    @Override
    public void setPresenter(GamePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void setCurrentPlayer(String playerName) {
        currentPlayerLabel.setText("Aktueller Spieler: " + playerName);
    }
}
