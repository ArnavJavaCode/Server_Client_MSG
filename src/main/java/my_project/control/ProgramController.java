package my_project.control;

import KAGO_framework.control.ViewController;
import my_project.model.BG;
import my_project.view.ChatWindow;
import my_project.view.UserWindow;

import javax.swing.*;
import java.awt.*;

/**
 * Ein Objekt der Klasse ProgramController dient dazu das Programm zu steuern.
 * Hinweise:
 * - Der Konstruktor sollte nicht geändert werden.
 * - Sowohl die startProgram()- als auch die updateProgram(...)-Methoden müssen vorhanden sein und ihre Signatur sollte
 *   nicht geändert werden
 * - Zusätzliche Methoden sind natürlich gar kein Problem
 */
public class ProgramController {

    //Attribute

    ChatClient test;
    ChatServer server;

    // Referenzen
    private final ViewController viewController;  // diese Referenz soll auf ein Objekt der Klasse viewController zeigen. Über dieses Objekt wird das Fenster gesteuert.
    private JFrame frame = new JFrame();
    /**
     * Konstruktor
     * Dieser legt das Objekt der Klasse ProgramController an, das den Programmfluss steuert.
     * Damit der ProgramController auf das Fenster zugreifen kann, benötigt er eine Referenz auf das Objekt
     * der Klasse viewController. Diese wird als Parameter übergeben.
     * @param viewController das viewController-Objekt des Programms
     */

    public ProgramController(ViewController viewController){

        this.viewController = viewController;
    }

    /**
     * Diese Methode wird genau ein mal nach Programmstart aufgerufen. Hier sollte also alles geregelt werden,
     * was zu diesem Zeipunkt passieren muss.
     */
    public void startProgram() {
        String ip = JOptionPane.showInputDialog(null, "Server IP:", "127.0.0.1");
        String name = JOptionPane.showInputDialog(null, "Nickname:");
        UserWindow window = new UserWindow();
        frame.setContentPane(window.getuserPanel());
        frame.setTitle("Select User");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(600, 629));
        frame.pack();
        frame.setVisible(true);
        server = new ChatServer(50000);
        test = new ChatClient("127.0.0.1", 50000);
    }

    /**
     * Diese Methode wird vom ViewController-Objekt automatisch mit jedem Frame aufgerufen (ca. 60mal pro Sekunde)
     * @param dt Zeit seit letztem Frame in Sekunden
     */
    public void updateProgram(double dt){
        if(test.isConnected()){
            System.out.println("Connected to server");
        }else{
            System.out.println("Disconnected from server");
    }
        test.send("LOGIN:test");
        test.close();
}}
