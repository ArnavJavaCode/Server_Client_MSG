package my_project.view;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class ChatWindow {
    private JPanel panelMain;
    private JTextField chatInput;
    private JLabel curuser;

    public JPanel getPanel() {
        return panelMain;
    }


    private void createUIComponents() {
        chatInput = new JTextField();
        Color bgcolor = new Color(57,58,64);
        LineBorder border = new LineBorder(bgcolor, 3, true);
        chatInput.setBorder(border);
    }
}
