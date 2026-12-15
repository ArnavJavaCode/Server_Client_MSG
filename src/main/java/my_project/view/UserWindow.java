package my_project.view;

import my_project.control.ChatClient;

import javax.swing.*;
import java.awt.*;

public class UserWindow {
    private JPanel userMain;
    private ChatClient client;
    private String myName;

    public JPanel getuserPanel() {
        return userMain;
    }

    public UserWindow(ChatClient client, String myName) {
        this.client = client;
        this.myName = myName;
        userMain.setLayout(new BoxLayout(userMain, BoxLayout.Y_AXIS));

        updateUserList(new String[]{});
    }

    public void updateUserList(String[] onlineUsers) {
        userMain.removeAll();

        addUserButton("Alle");

        for (String user : onlineUsers) {
            if (!user.isEmpty() && !user.equals(myName)) {
                addUserButton(user);
            }
        }

        userMain.revalidate();
        userMain.repaint();
    }

    private void addUserButton(String targetName) {
        JButton userbutton = new JButton(targetName);
        userbutton.setBackground(new Color(88, 101, 242));
        userbutton.setForeground(new Color(219, 222, 225));

        userbutton.addActionListener(e -> openChatWith(targetName));

        JPanel userowWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        userowWrapper.setOpaque(false);
        userowWrapper.add(userbutton);
        userMain.add(userowWrapper);
    }


    public ChatWindow openChatWith(String targetName) {
        ChatWindow curChatWindow = new ChatWindow(client, targetName);

        JFrame frame = new JFrame(myName + " -> Chat mit " + targetName);
        frame.setContentPane(curChatWindow.getPanel());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setPreferredSize(new Dimension(1280, 720));
        frame.pack();
        frame.setVisible(true);

        return curChatWindow;
    }
}
