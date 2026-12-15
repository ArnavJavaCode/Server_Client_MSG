package my_project.view;

import my_project.control.ChatClient;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ChatWindow {
    private JPanel panelMain;
    private JTextField chatInput;
    private JLabel curuser;
    private JScrollPane MSG_Holder;
    private JPanel MSGS;

    private ChatClient client;
    private String targetUser;

    public JPanel getPanel() {
        return panelMain;
    }

    public void setCuruser(String username) {
        this.targetUser = username;
        curuser.setText(username);
    }

    public ChatWindow(ChatClient client, String targetUser) {
        this.client = client;
        setCuruser(targetUser);

        Color bgcolor = new Color(57, 58, 64);
        Color darkline = new Color(25, 26, 28);
        MSG_Holder.setBackground(bgcolor);
        MSG_Holder.setBorder(new LineBorder(darkline));
        MSG_Holder.getVerticalScrollBar().setUnitIncrement(16);
        MSGS.setLayout(new BoxLayout(MSGS, BoxLayout.Y_AXIS));
        MSGS.setBackground(bgcolor);

        chatInput.addActionListener(e -> {
            String txt = chatInput.getText().trim();

            if (!txt.isEmpty()) {
                addMSG(txt);

                if (client != null) {
                    if (this.targetUser.equals("Alle")) {
                        client.sendeNachricht(txt);
                    } else {
                        client.sendeNachricht("/w " + this.targetUser + " " + txt);
                    }
                }

                chatInput.setText("");
            }
        });
    }

    private void addMSG(String text) {
        JTextArea messageBox = new JTextArea(text);
        messageBox.setEditable(false);
        messageBox.setLineWrap(true);
        messageBox.setWrapStyleWord(true);
        if (text.length() > 35) messageBox.setColumns(35);

        Color msgboxcolor = new Color(88, 101, 242);
        messageBox.setBackground(msgboxcolor);
        messageBox.setForeground(new Color(219, 222, 225));
        messageBox.setBorder(new LineBorder(msgboxcolor, 10, true));
        messageBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JPanel rowWrapper = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rowWrapper.setOpaque(false);
        rowWrapper.add(messageBox);

        MSGS.add(rowWrapper);
        MSGS.revalidate();
        MSGS.repaint();

        SwingUtilities.invokeLater(() -> {
            JScrollBar verticalBar = MSG_Holder.getVerticalScrollBar();
            verticalBar.setValue(verticalBar.getMaximum());
        });
    }

    public void addIncomingMSG(String text) {
        JTextArea messageBox = new JTextArea(text);
        messageBox.setEditable(false);
        messageBox.setLineWrap(true);
        messageBox.setWrapStyleWord(true);
        if (text.length() > 35) messageBox.setColumns(35);

        Color incomingColor = new Color(43, 45, 49);
        messageBox.setBackground(incomingColor);
        messageBox.setForeground(new Color(219, 222, 225));
        messageBox.setBorder(new LineBorder(incomingColor, 10, true));
        messageBox.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        JPanel rowWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rowWrapper.setOpaque(false);
        rowWrapper.add(messageBox);

        MSGS.add(rowWrapper, MSGS.getComponentCount() - 1);
        MSGS.revalidate();
        MSGS.repaint();

        SwingUtilities.invokeLater(() -> {
            JScrollBar verticalBar = MSG_Holder.getVerticalScrollBar();
            verticalBar.setValue(verticalBar.getMaximum());
        });
    }

    private void createUIComponents() {
        chatInput = new JTextField();
        Color bgcolor = new Color(57, 58, 64);
        LineBorder border = new LineBorder(bgcolor, 4, true);
        chatInput.setBorder(border);
    }
}
