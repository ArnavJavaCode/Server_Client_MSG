package my_project.view;

import my_project.control.ChatServer;

import javax.swing.*;
import java.awt.*;

public class UserWindow {
    private JPanel userMain;


    public JPanel getuserPanel() {
        return userMain;
    }

    public UserWindow() {
        userMain.setLayout(new BoxLayout(userMain, BoxLayout.Y_AXIS));
        //placeholder muss noch eine echte Nutzerliste geben
        int[] placeholder = {0, 1, 2, 3, 4, 5, 6, 7};
        for (int i = 0; i < placeholder.length; i++) {
            JButton userbutton = new JButton();
            userbutton.setText("new user");

            userbutton.addActionListener(e -> {
                JFrame frame = new JFrame("MSG");
                frame.setContentPane(new ChatWindow().getPanel());
                frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                frame.setPreferredSize(new Dimension(1280, 720));
                frame.pack();
                frame.setVisible(true);
            });

            userbutton.setBackground(new Color(88, 101, 242));
            userbutton.setForeground(new Color(219, 222, 225));

            JPanel userowWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
            userowWrapper.setOpaque(false);
            userowWrapper.add(userbutton);

            userMain.add(userowWrapper);
        }
    }
}
