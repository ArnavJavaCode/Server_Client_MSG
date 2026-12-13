package my_project.control;

import KAGO_framework.model.abitur.datenstrukturen.List;
import KAGO_framework.model.abitur.netz.Server;
import my_project.model.Nutzer;

public class ChatServer extends Server {

    private List<Nutzer> pNutzerListe;

    public ChatServer(int pServerPort, List<Nutzer> pNutzerListe) {
        super(pServerPort);
        this.pNutzerListe = pNutzerListe;
    }

    public List<Nutzer> getpNutzerListe() {
        return pNutzerListe;
    }

    @Override
    public void processNewConnection(String pClientIP, int pClientPort) {

    }

    @Override
    public void processMessage(String pClientIP, int pClientPort, String pMessage) {
    }

    @Override
    public void processClosingConnection(String pClientIP, int pClientPort) {

    }
}
