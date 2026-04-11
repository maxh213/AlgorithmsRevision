import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    UIManager.put("control", new java.awt.Color(30, 34, 42));
                    UIManager.put("nimbusBase", new java.awt.Color(40, 44, 52));
                    UIManager.put("nimbusBlueGrey", new java.awt.Color(60, 64, 72));
                    UIManager.put("nimbusFocus", new java.awt.Color(88, 166, 255));
                    UIManager.put("nimbusLightBackground", new java.awt.Color(22, 27, 34));
                    UIManager.put("nimbusSelectionBackground", new java.awt.Color(88, 166, 255));
                    UIManager.put("text", new java.awt.Color(201, 209, 217));
                    UIManager.put("nimbusSelectedText", java.awt.Color.WHITE);
                    UIManager.put("nimbusDisabledText", new java.awt.Color(100, 100, 100));
                    UIManager.put("info", new java.awt.Color(30, 34, 42));
                    break;
                }
            }
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new SortingVisualizer());
    }
}
