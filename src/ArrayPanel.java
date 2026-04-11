import javax.swing.*;
import java.awt.*;

public class ArrayPanel extends JPanel {

    private int[] array;
    private int[] barStates; // 0=default, 1=comparing, 2=swapping, 3=sorted
    private int maxValue;

    private static final Color BG = new Color(13, 17, 23);
    private static final Color DEFAULT_COLOR = new Color(100, 180, 255);
    private static final Color COMPARE_COLOR = new Color(255, 85, 85);
    private static final Color SWAP_COLOR = new Color(80, 250, 123);
    private static final Color SORTED_COLOR = new Color(163, 113, 247);

    public ArrayPanel() {
        setBackground(BG);
        setPreferredSize(new Dimension(900, 450));
    }

    public synchronized void setArray(int[] newArray) {
        this.array = newArray.clone();
        this.barStates = new int[newArray.length];
        this.maxValue = 0;
        for (int v : newArray) {
            if (v > maxValue) maxValue = v;
        }
        repaint();
    }

    public synchronized void updateBar(int index, int value) {
        if (array != null && index >= 0 && index < array.length) {
            array[index] = value;
            if (value > maxValue) maxValue = value;
            barStates[index] = 2; // green for set
            repaint();
        }
    }

    public synchronized void highlight(int i, int j, int state) {
        clearNonSorted();
        if (barStates != null) {
            if (i >= 0 && i < barStates.length) barStates[i] = state;
            if (j >= 0 && j < barStates.length) barStates[j] = state;
        }
        repaint();
    }

    public synchronized void markSorted(int index) {
        if (barStates != null && index >= 0 && index < barStates.length) {
            barStates[index] = 3;
        }
        repaint();
    }

    private void clearNonSorted() {
        if (barStates != null) {
            for (int i = 0; i < barStates.length; i++) {
                if (barStates[i] != 3) {
                    barStates[i] = 0;
                }
            }
        }
    }

    @Override
    protected synchronized void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (array == null || array.length == 0) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int pad = 8;
        int drawW = w - 2 * pad;
        int drawH = h - 2 * pad;

        double barWidth = (double) drawW / array.length;
        int gap = barWidth > 4 ? 1 : 0;

        for (int i = 0; i < array.length; i++) {
            int barH = Math.max(1, (int) ((double) array[i] / maxValue * drawH));
            int x = pad + (int) (i * barWidth);
            int y = h - pad - barH;
            int bw = Math.max(1, (int) barWidth - gap);

            Color color;
            switch (barStates != null ? barStates[i] : 0) {
                case 1:  color = COMPARE_COLOR; break;
                case 2:  color = SWAP_COLOR; break;
                case 3:  color = SORTED_COLOR; break;
                default: color = DEFAULT_COLOR; break;
            }

            g2.setColor(color);
            g2.fillRect(x, y, bw, barH);
        }

        // Draw legend in top-right corner
        drawLegend(g2, w);
    }

    private void drawLegend(Graphics2D g2, int panelWidth) {
        String[] labels = {"Default", "Comparing", "Swapping", "Sorted"};
        Color[] colors = {DEFAULT_COLOR, COMPARE_COLOR, SWAP_COLOR, SORTED_COLOR};
        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
        FontMetrics fm = g2.getFontMetrics();

        int boxSize = 10;
        int spacing = 8;
        int totalWidth = 0;
        for (String label : labels) {
            totalWidth += boxSize + 4 + fm.stringWidth(label) + spacing;
        }

        int x = panelWidth - totalWidth - 12;
        int y = 16;

        for (int i = 0; i < labels.length; i++) {
            g2.setColor(colors[i]);
            g2.fillRect(x, y - boxSize + 2, boxSize, boxSize);
            x += boxSize + 4;
            g2.setColor(new Color(160, 170, 180));
            g2.drawString(labels[i], x, y);
            x += fm.stringWidth(labels[i]) + spacing;
        }
    }
}
