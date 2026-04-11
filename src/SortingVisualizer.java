import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.Random;

public class SortingVisualizer extends JFrame implements SortCallback {

    private static final Color BG_DARK = new Color(13, 17, 23);
    private static final Color BG_SURFACE = new Color(22, 27, 34);
    private static final Color BORDER_COLOR = new Color(48, 54, 61);
    private static final Color TEXT_PRIMARY = new Color(201, 209, 217);
    private static final Color TEXT_DIM = new Color(125, 133, 144);
    private static final Color ACCENT = new Color(88, 166, 255);

    private final SortingAlgorithm[] algorithms = {
        new BubbleSortAlgorithm(),
        new SelectionSortAlgorithm(),
        new InsertionSortAlgorithm(),
        new ShellSortAlgorithm(),
        new MergeSortAlgorithm(),
        new QuickSortAlgorithm(),
        new HeapSortAlgorithm()
    };

    private ArrayPanel arrayPanel;
    private JComboBox<String> algoSelector;
    private JSlider sizeSlider;
    private JSlider speedSlider;
    private JLabel sizeLabel;
    private JLabel speedLabel;
    private JButton startBtn, pauseBtn, resetBtn;
    private JLabel statsLabel;
    private JLabel statusLabel;
    private JLabel complexityLabel;
    private JTextArea descArea;

    private int[] array;
    private SortingAlgorithm currentAlgorithm;
    private Thread sortThread;

    private volatile boolean paused = false;
    private volatile boolean stopped = true;

    public SortingVisualizer() {
        currentAlgorithm = algorithms[0];
        buildUI();
        generateArray();
        updateInfoPanel();
        setVisible(true);
    }

    private void buildUI() {
        setTitle("Sorting Algorithm Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setMinimumSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout(0, 0));

        add(buildControlPanel(), BorderLayout.NORTH);

        arrayPanel = new ArrayPanel();
        arrayPanel.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(arrayPanel, BorderLayout.CENTER);

        add(buildInfoPanel(), BorderLayout.SOUTH);
    }

    // ── Control Panel ────────────────────────────────────────────────

    private JPanel buildControlPanel() {
        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(BG_SURFACE);
        outer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        // Row 1: selectors and sliders
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        row1.setOpaque(false);

        String[] names = new String[algorithms.length];
        for (int i = 0; i < algorithms.length; i++) names[i] = algorithms[i].getName();
        algoSelector = new JComboBox<>(names);
        algoSelector.setPreferredSize(new Dimension(155, 28));
        algoSelector.addActionListener(e -> {
            currentAlgorithm = algorithms[algoSelector.getSelectedIndex()];
            updateInfoPanel();
        });

        sizeSlider = new JSlider(10, 300, 100);
        sizeSlider.setPreferredSize(new Dimension(130, 28));
        sizeSlider.setOpaque(false);
        sizeLabel = dimLabel("100");
        sizeSlider.addChangeListener(e -> {
            sizeLabel.setText(String.valueOf(sizeSlider.getValue()));
            if (!sizeSlider.getValueIsAdjusting() && stopped) generateArray();
        });

        speedSlider = new JSlider(1, 100, 50);
        speedSlider.setPreferredSize(new Dimension(130, 28));
        speedSlider.setOpaque(false);
        speedLabel = dimLabel("50");
        speedSlider.addChangeListener(e -> speedLabel.setText(String.valueOf(speedSlider.getValue())));

        row1.add(labeled("Algorithm", algoSelector));
        row1.add(labeled("Size", sizeSlider, sizeLabel));
        row1.add(labeled("Speed", speedSlider, speedLabel));

        // Row 2: buttons
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        row2.setOpaque(false);

        startBtn  = styledButton("Start",  new Color(46, 160, 67));
        pauseBtn  = styledButton("Pause",  new Color(210, 153, 34));
        resetBtn  = styledButton("Reset",  new Color(248, 81, 73));
        pauseBtn.setEnabled(false);

        startBtn.addActionListener(e -> startSort());
        pauseBtn.addActionListener(e -> togglePause());
        resetBtn.addActionListener(e -> reset());

        row2.add(startBtn);
        row2.add(pauseBtn);
        row2.add(resetBtn);

        outer.add(row1, BorderLayout.NORTH);
        outer.add(row2, BorderLayout.SOUTH);
        return outer;
    }

    // ── Info Panel ───────────────────────────────────────────────────

    private JPanel buildInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 0));
        panel.setBackground(BG_SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        // Left: description
        descArea = new JTextArea(2, 50);
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setBackground(BG_SURFACE);
        descArea.setForeground(TEXT_PRIMARY);
        descArea.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descArea.setBorder(BorderFactory.createEmptyBorder());

        // Right: stats
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBackground(BG_SURFACE);

        complexityLabel = new JLabel(" ");
        complexityLabel.setForeground(TEXT_DIM);
        complexityLabel.setFont(new Font("Monospaced", Font.PLAIN, 12));
        complexityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        statsLabel = new JLabel("Comparisons: 0   Swaps: 0");
        statsLabel.setForeground(ACCENT);
        statsLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        statsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        statusLabel = new JLabel("Ready");
        statusLabel.setForeground(TEXT_DIM);
        statusLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        right.add(complexityLabel);
        right.add(Box.createVerticalStrut(4));
        right.add(statsLabel);
        right.add(Box.createVerticalStrut(4));
        right.add(statusLabel);

        panel.add(descArea, BorderLayout.CENTER);
        panel.add(right, BorderLayout.EAST);
        return panel;
    }

    private void updateInfoPanel() {
        if (currentAlgorithm == null) return;
        descArea.setText(currentAlgorithm.getName() + ": " + currentAlgorithm.getDescription());
        complexityLabel.setText(
            "Best: " + currentAlgorithm.getBestTime()
            + "  Avg: " + currentAlgorithm.getAverageTime()
            + "  Worst: " + currentAlgorithm.getWorstTime()
            + "  Space: " + currentAlgorithm.getSpaceComplexity()
            + "  Stable: " + (currentAlgorithm.isStable() ? "Yes" : "No")
        );
    }

    // ── Array Generation ─────────────────────────────────────────────

    private void generateArray() {
        int size = sizeSlider.getValue();
        array = new int[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(size) + 1;
        }
        arrayPanel.setArray(array);
        statsLabel.setText("Comparisons: 0   Swaps: 0");
        statusLabel.setText("Ready");
    }

    // ── Sort Control ─────────────────────────────────────────────────

    private void startSort() {
        if (!stopped) return;
        stopped = false;
        paused = false;

        startBtn.setEnabled(false);
        pauseBtn.setEnabled(true);
        algoSelector.setEnabled(false);
        sizeSlider.setEnabled(false);
        statusLabel.setText("Sorting...");

        int[] copy = array.clone();
        arrayPanel.setArray(copy);

        sortThread = new Thread(() -> {
            currentAlgorithm.execute(copy, this);
            SwingUtilities.invokeLater(() -> {
                stopped = true;
                startBtn.setEnabled(true);
                pauseBtn.setEnabled(false);
                pauseBtn.setText("Pause");
                algoSelector.setEnabled(true);
                sizeSlider.setEnabled(true);
                statusLabel.setText("Complete!");
            });
        });
        sortThread.setDaemon(true);
        sortThread.start();
    }

    private void togglePause() {
        paused = !paused;
        pauseBtn.setText(paused ? "Resume" : "Pause");
        statusLabel.setText(paused ? "Paused" : "Sorting...");
    }

    private void reset() {
        stopped = true;
        paused = false;
        if (sortThread != null) sortThread.interrupt();
        startBtn.setEnabled(true);
        pauseBtn.setEnabled(false);
        pauseBtn.setText("Pause");
        algoSelector.setEnabled(true);
        sizeSlider.setEnabled(true);
        generateArray();
    }

    // ── SortCallback ─────────────────────────────────────────────────

    @Override public void onCompare(int i, int j)       { arrayPanel.highlight(i, j, 1); }
    @Override public void onSwap(int i, int j)          { arrayPanel.highlight(i, j, 2); }
    @Override public void onSet(int index, int value)   { arrayPanel.updateBar(index, value); }
    @Override public void onMarkSorted(int index)       { arrayPanel.markSorted(index); }

    @Override
    public void updateStats(long comparisons, long swaps) {
        if ((comparisons + swaps) % 5 == 0) { // throttle UI updates
            SwingUtilities.invokeLater(() ->
                statsLabel.setText("Comparisons: " + comparisons + "   Swaps: " + swaps)
            );
        }
    }

    @Override
    public int getDelay() {
        int speed = speedSlider.getValue(); // 1-100
        if (speed >= 100) return 0;
        return Math.max(1, 100 / speed);
    }

    @Override public boolean isPaused()  { return paused; }
    @Override public boolean isStopped() { return stopped; }

    // ── UI Helpers ───────────────────────────────────────────────────

    private JPanel labeled(String text, JComponent comp) {
        return labeled(text, comp, null);
    }

    private JPanel labeled(String text, JComponent comp, JLabel valueLabel) {
        JPanel p = new JPanel(new BorderLayout(4, 1));
        p.setOpaque(false);
        JLabel l = dimLabel(text);
        l.setFont(new Font("SansSerif", Font.PLAIN, 11));
        p.add(l, BorderLayout.NORTH);
        if (valueLabel != null) {
            JPanel inner = new JPanel(new BorderLayout(4, 0));
            inner.setOpaque(false);
            inner.add(comp, BorderLayout.CENTER);
            valueLabel.setPreferredSize(new Dimension(30, 20));
            inner.add(valueLabel, BorderLayout.EAST);
            p.add(inner, BorderLayout.CENTER);
        } else {
            p.add(comp, BorderLayout.CENTER);
        }
        return p;
    }

    private JLabel dimLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT_DIM);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        return l;
    }

    private JButton styledButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setPreferredSize(new Dimension(85, 30));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }
}
