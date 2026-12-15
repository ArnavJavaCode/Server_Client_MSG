package my_project.control;

import KAGO_framework.control.ViewController;
import my_project.view.UserWindow;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ProgramController {

    private ChatClient client;
    private ChatServer server;

    private final ViewController viewController;
    private JFrame frame = new JFrame();

    public ProgramController(ViewController viewController) {
        this.viewController = viewController;
    }

    public void startProgram() {
        String ip = JOptionPane.showInputDialog(null, "Server IP:", "127.0.0.1");
        String name = JOptionPane.showInputDialog(null, "Nickname:");

        if (ip == null || ip.trim().isEmpty()) ip = "127.0.0.1";
        if (name == null || name.trim().isEmpty()) name = "Gast";

        // Startet den Server (falls Port 50000 schon belegt ist, passiert durch Server.java einfach nichts)
        if (ip.equals("127.0.0.1")) {
            server = new ChatServer(50000);
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }

        client = new ChatClient(ip.trim(), 50000);
        UserWindow window = new UserWindow(client, name.trim());
        client.setUserWindow(window);

        frame.setContentPane(window.getuserPanel());
        frame.setTitle("Online-Nutzer (" + name.trim() + ")");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (client != null) client.abmelden();
            }
        });
        frame.setPreferredSize(new Dimension(400, 500));
        frame.pack();
        frame.setVisible(true);

        try { Thread.sleep(150); } catch (InterruptedException ignored) {}
        client.anmelden(name.trim());
    }

    public void updateProgram(double dt) {
    }
}
