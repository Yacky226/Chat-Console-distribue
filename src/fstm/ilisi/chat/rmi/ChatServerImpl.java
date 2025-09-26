package fstm.ilisi.chat.rmi;


import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

// Implémentation du serveur RMI, gère la logique métier du chat (clients, messages, horodatage Lamport)
public class ChatServerImpl extends UnicastRemoteObject implements IchatServer {
    // Liste des clients connectés (objets distants)
    private List<IchatClient> clients;
    // Liste des noms d'utilisateur pour vérifier l'unicité
    private List<String> usernames;
    // Horodatage logique Lamport du serveur
    private int serverTimestamp;

    // Constructeur : initialise les listes et l'horodatage
    public ChatServerImpl() throws RemoteException {
        clients = new ArrayList<>();
        usernames = new ArrayList<>();
        serverTimestamp = 0;
    }

    // Enregistre un nouveau client avec son nom d'utilisateur
    @Override
    public synchronized void registerClient(IchatClient client, String username) throws RemoteException {
        // Vérifie si le nom d'utilisateur est déjà pris
        if (!usernames.contains(username)) {
            clients.add(client);
            usernames.add(username);
            System.out.println("Client " + username + " registered.");
            // Diffuse un message pour signaler l'arrivée du client
            broadcastMessage("Server", username + " has joined the chat.", serverTimestamp);
        } else {
            throw new RemoteException("Username " + username + " is already taken.");
        }
    }

    // Reçoit un message d'un client et le relaie à tous les clients
    @Override
    public synchronized void sendMessage(String username, String message, int clientTimestamp) throws RemoteException {
        // Mise à jour de l'horodatage Lamport : max(local, reçu) + 1
        serverTimestamp = Math.max(serverTimestamp, clientTimestamp) + 1;
        System.out.println("Received message from " + username + ": " + message + " [Timestamp: " + serverTimestamp + "]");
        // Diffuse le message à tous les clients
        broadcastMessage(username, message, serverTimestamp);
    }

    // Méthode privée pour diffuser un message à tous les clients
    private void broadcastMessage(String username, String message, int timestamp) throws RemoteException {
        // Parcourt la liste des clients et appelle receiveMessage sur chacun
        for (IchatClient client : clients) {
            try {
                client.receiveMessage(username, message, timestamp);
            } catch (RemoteException e) {
                // Affiche une erreur si un client est injoignable (peut-être déconnecté)
                System.err.println("Error sending message to a client: " + e.getMessage());
            }
        }
    }
}