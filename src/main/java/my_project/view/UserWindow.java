package my_project.view;

import my_project.control.ChatClient;

import javax.swing.*;
import java.awt.*;

public class UserWindow {
    private JPanel userMain;
    private ChatClient client;
    private String myName;

    // Einfach nur EINE Variable statt komplizierter HashMaps!
    private ChatWindow aktuellesChatFenster;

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

        // Button für den Gruppenchat
        addUserButton("Alle");

        // Buttons für alle anderen eingeloggten Nutzer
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
        aktuellesChatFenster = new ChatWindow(client, targetName);

        JFrame frame = new JFrame(myName + " -> Chat mit " + targetName);
        frame.setContentPane(aktuellesChatFenster.getPanel());
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Schließt ganz normal
        frame.setPreferredSize(new Dimension(800, 600));
        frame.pack();
        frame.setVisible(true);

        return aktuellesChatFenster;
    }

    public ChatWindow getAktuellesChatFenster() {
        return aktuellesChatFenster;
    }
}
