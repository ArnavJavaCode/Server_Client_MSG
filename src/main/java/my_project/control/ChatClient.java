package my_project.control;

import KAGO_framework.model.abitur.netz.Client;

public class ChatClient extends Client{

    public ChatClient(String pServerIP,int pServerPort) {
        super(pServerIP, pServerPort);
    }

    @Override
    public void processMessage(String pMessage) {
    }

    public void anmelden(String name){
        send("LOGIN:"+ name);
    }
    public void abmelden(){
        send("QUIT");
    }
    public void wechselRaum(String raum){
        send("JOIN:" + raum);
    }
    public void sendeNachricht(String nachricht){

    }
}
