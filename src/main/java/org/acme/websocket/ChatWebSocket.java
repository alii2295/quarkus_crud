package org.acme.websocket;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/chat")  // URL du WebSocket
@ApplicationScoped

//Vous ouvrez chat.html → vous rejoignez le groupe
//
//Le serveur vous ajoute à la liste
//
//Le serveur dit à TOUT le monde : "Nouvel utilisateur connecté"
public class ChatWebSocket {

    //sessions(personnes) connectés
    private static final CopyOnWriteArraySet<Session> sessions = new CopyOnWriteArraySet<>();

    @OnOpen//quand quelqu'un ouvre la page(arrive dans le chat)
    public void onOpen(Session session) {
        sessions.add(session);//ajouter session(personne) au groupe
        broadcast("Nouvel utilisateur connecté");
        System.out.println("Connecté: " + session.getId());
    }

    @OnClose//quelqu'un ferme la page(quiite le chat)
    public void onClose(Session session) {
        sessions.remove(session);//retirer session(personne) du groupe
        broadcast("Utilisateur déconnecté");
        System.out.println("Déconnecté: " + session.getId());
    }

    @OnMessage//quelqu'un envoie un message
    public void onMessage(String message, Session session) {
        System.out.println("Message: " + message);
        broadcast(message);// Envoyer le message à TOUT le monde
    }

    private void broadcast(String message) {
        for (Session session : sessions) {// Pour chaque membre du groupe
            session.getAsyncRemote().sendText(message);// Envoyer le message
        }
    }
}
//Vous tapez "Salut" dans l'onglet 1
//
//Le serveur reçoit "Salut"
//
//Le serveur envoie "Salut" à TOUS les membres du groupe
//Vous fermez l'onglet
//
//Le serveur vous enlève de la liste
//
//Le serveur dit à TOUT le monde : "Utilisateur déconnecté"

//Ces 3 méthodes gèrent tout le cycle de vie d'une connexion WebSocket(@onopen , @onclose,@message)