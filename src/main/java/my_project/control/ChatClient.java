package my_project.control;

import KAGO_framework.model.abitur.netz.Client;
import my_project.view.ChatWindow;
import my_project.view.UserWindow;

import javax.swing.*;

public class ChatClient extends Client {

    private UserWindow userWindow;
    private String myName = "";

    public ChatClient(String pServerIP, int pServerPort) {
        super(pServerIP, pServerPort);
    }

    public void setUserWindow(UserWindow userWindow) {
        this.userWindow = userWindow;
    }

    @Override
    public void processMessage(String pMessage) {
        if (pMessage.startsWith("USERLIST:")) {
            String rawList = pMessage.substring(9);
            String[] users = rawList.isEmpty() ? new String[]{} : rawList.split(":");
            SwingUtilities.invokeLater(() -> {
                if (userWindow != null) userWindow.updateUserList(users);
            });
        } else if (pMessage.startsWith("CHAT:")) {
            String[] parts = pMessage.split(":", 3);
            if (parts.length == 3 && !parts[1].equals(myName)) {
                SwingUtilities.invokeLater(() -> {
                    if (userWindow != null) {
                        ChatWindow win = userWindow.getAktuellesChatFenster();
                        if (win == null) win = userWindow.openChatWith("Alle");
                        win.addIncomingMSG(parts[1] + ": " + parts[2]);
                    }
                });
            }
        } else if (pMessage.startsWith("PRIVAT:")) {
            String[] parts = pMessage.split(":", 3);
            if (parts.length == 3) {
                SwingUtilities.invokeLater(() -> {
                    if (userWindow != null) {
                        ChatWindow win = userWindow.getAktuellesChatFenster();
                        if (win == null) win = userWindow.openChatWith(parts[1]);
                        win.addIncomingMSG(parts[1] + ": " + parts[2]);
                    }
                });
            }
        } else if (pMessage.startsWith("ERR:")) {
            SwingUtilities.invokeLater(() ->
                    JOptionPane.showMessageDialog(null, "Server Fehler: " + pMessage.substring(4))
            );
        }
    }

    public void anmelden(String name) {
        this.myName = name;
        send("LOGIN:" + name);
    }

    public void abmelden() {
        send("QUIT");
        close();
    }

    public void sendeNachricht(String nachricht) {
        if (nachricht.startsWith("/w ")) {
            String[] teile = nachricht.split(" ", 3);
            if (teile.length == 3) {
                send("WHISPER:" + teile[1] + ":" + teile[2]);
            }
        } else {
            send("MSG:" + nachricht);
        }
    }
}
