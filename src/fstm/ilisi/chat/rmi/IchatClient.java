package fstm.ilisi.chat.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Interface RMI pour les clients, utilisée par le serveur pour envoyer des messages
public interface IchatClient extends Remote {
    // Reçoit un message diffusé par le serveur
    // Paramètres : username (expéditeur), message (contenu), timestamp (horodatage Lamport)
    void receiveMessage(String username, String message, int timestamp) throws RemoteException;
}