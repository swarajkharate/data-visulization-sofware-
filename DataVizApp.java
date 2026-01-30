import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class DataVizApp extends JFrame {
    public DataVizApp() {
        setTitle("Java Data Visualization Software"); // [cite: 16]
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Sample Efficiency Data [cite: 17, 34]
        ChartPanel chart = new ChartPanel(Arrays.asList(85.0, 92.0, 78.0, 88.0, 95.0));
        add(chart, BorderLayout.CENTER);

        JButton loadBtn = new JButton("Load CSV Data");
        add(loadBtn, BorderLayout.SOUTH);

        setSize(800, 500);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DataVizApp().setVisible(true));
    }
}