import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ChartPanel extends JPanel {
    private List<Double> data;

    public ChartPanel(List<Double> data) {
        this.data = data;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        int pad = 60;
        int w = getWidth() - 2 * pad;
        int h = getHeight() - 2 * pad;
        
        double max = data.stream().max(Double::compare).orElse(100.0);

        // Draw Axes [cite: 22]
        g2.drawLine(pad, pad, pad, pad + h); 
        g2.drawLine(pad, pad + h, pad + w, pad + h);

        int barW = w / Math.max(1, data.size());
        for (int i = 0; i < data.size(); i++) {
            int barH = (int) ((data.get(i) / max) * h);
            g2.setColor(new Color(180, 50, 80)); // Pink/Red theme [cite: 2]
            g2.fillRect(pad + (i * barW), pad + h - barH, barW - 10, barH);
        }
    }
}