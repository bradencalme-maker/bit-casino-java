package games.slots;

import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import menu.CasinoColors;
import javax.swing.JLabel;
import javax.swing.Box;
import java.awt.Font;
import java.awt.Component;
import javax.swing.SwingConstants;

/** Displays the most recent slots win. */
public class SlotsWinPanel extends JPanel {

    private JLabel winType;

    public SlotsWinPanel() {
        setPreferredSize(new Dimension(100, 600));
        setBackground(CasinoColors.DEEP_BURGUNDY);

        setBorder(BorderFactory.createMatteBorder(
            0, 3, 0, 0, CasinoColors.GOLDEN_YELLOW));

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("LAST WIN");
        winType = new JLabel(formatVertical(""));

        styleLabel(title);
        styleLabel(winType);

        title.setFont(new Font("Monospaced", Font.BOLD, 18));
        winType.setFont(new Font("Monospaced", Font.BOLD, 28));

        this.add(Box.createVerticalStrut(25));
        this.add(title);
        this.add(Box.createVerticalGlue());
        this.add(winType);
        this.add(Box.createVerticalGlue());
    }

    /** Applies the shared styling to a label. */
    private void styleLabel(JLabel label) {
        label.setForeground(CasinoColors.GOLDEN_YELLOW);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setHorizontalAlignment(SwingConstants.CENTER);
    }

    /** Formats the win type vertically. */
    private String formatVertical(String result) {
        String text = "<html><div style='text-align: center;'>";

        for (int i = 0; i < result.length(); i++) {
            text += result.charAt(i);

            if (i < result.length() - 1) {
                text += "<br>";
            }
        }

        text += "</div></html>";

        return text;
    }

    /** Updates the most recent win displayed. */
    public void updateWin(String result) {
        winType.setText(formatVertical(result));
    }
}
