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
        String name = JOptionPane.showInputDialog(null, "Nickname:");

        if (name == null || name.trim().isEmpty()) name = "Gast";


        server = new ChatServer(50000);


        client = new ChatClient("127.0.0.1", 50000);
        UserWindow window = new UserWindow(client, name.trim());
        client.setUserWindow(window);

        if(client.isConnected()){
            System.out.println("Client is connected!");
        }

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

        client.anmelden(name.trim());
    }

    public void updateProgram(double dt) {
    }
}
