package fstm.ilisi.chat.rmi;


import java.rmi.Remote;
import java.rmi.RemoteException;

// Interface RMI pour le serveur, utilisée par les clients pour interagir avec le serveur
public interface IchatServer extends Remote {
    // Enregistre un client avec son nom d'utilisateur
    // Paramètres : client (référence à l'objet distant du client), username (nom choisi)
    void registerClient(IchatClient client, String username) throws RemoteException;

    // Reçoit un message d'un client et le relaie à tous les clients
    // Paramètres : username (expéditeur), message (contenu), timestamp (horodatage Lamport)
    void sendMessage(String username, String message, int timestamp) throws RemoteException;
}