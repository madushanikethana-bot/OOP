import javax.swing.*;
import java.awt.*;

public class UIUtils {

    public static JPanel buildPlaceholderPanel(String text) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        JLabel l = new JLabel(text);
        l.setFont(new Font("Arial", Font.ITALIC, 16));
        l.setForeground(Color.GRAY);
        p.add(l);
        return p;
    }
}