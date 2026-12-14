package my_project.view;

import my_project.control.ChatServer;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class UserWindow {
    private JPanel userMain;


    public JPanel getuserPanel() {
        return userMain;
    }

    public UserWindow() {
        userMain.setLayout(new BoxLayout(userMain, BoxLayout.Y_AXIS));
        //placeholder muss noch eine echte Nutzerliste geben
        String[] placeholder = {"Alice", "Bob", "Pumpkin", "Yeah"};
        for (int i = 0; i < placeholder.length; i++) {
            int curindex = i;
            JButton userbutton = new JButton();
            userbutton.setText(placeholder[curindex]);
            userbutton.setToolTipText("User: " + placeholder[curindex]);

            userbutton.addActionListener(e -> {
                JFrame frame = new JFrame("MSG");
                ChatWindow curChatWindow = new ChatWindow();
                frame.setContentPane(curChatWindow.getPanel());
                curChatWindow.setCuruser(placeholder[curindex]);
                frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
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
