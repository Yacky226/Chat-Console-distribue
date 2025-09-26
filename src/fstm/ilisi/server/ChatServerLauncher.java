package fstm.ilisi.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import fstm.ilisi.chat.rmi.ChatServerImpl;
import fstm.ilisi.chat.rmi.IchatServer;
// Classe responsable du démarrage du serveur et de la configuration RMI (Naming)
public class ChatServerLauncher {
    // Port par défaut pour le registre RMI
    private static final int RMI_PORT = 1099;
    // Nom sous lequel le serveur est publié dans le registre
    private static final String SERVER_NAME = "ChatServer";

    // Point d'entrée pour démarrer le serveur
    public static void main(String[] args) {
        try {
            // Crée un registre RMI sur le port 1099
            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            // Crée une instance du serveur (logique métier)
            IchatServer server = new ChatServerImpl();
            // Publie le serveur dans le registre sous le nom "ChatServer"
            registry.rebind(SERVER_NAME, server);
            System.out.println("Chat Server is running on port " + RMI_PORT + " with name " + SERVER_NAME);
        } catch (Exception e) {
            // Affiche une erreur si le serveur ne peut pas démarrer
            System.err.println("Server startup error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}