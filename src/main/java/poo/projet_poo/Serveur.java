/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

import java.io.*;
import java.net.*;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 *
 * @author ylanl
 */
public class Serveur {
    private ServerSocket serverSocket;
    private Socket client1Socket;
    private Socket client2Socket;
    private ObjectOutputStream out1;
    private ObjectOutputStream out2;
    private ObjectInputStream in1;
    private ObjectInputStream in2;

    public Serveur() {
    }

    public void start(int port) throws IOException, ClassNotFoundException {
        Random r = new Random();
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Server sur le port " + port);
            System.out.println("En attente de 2 joueurs...");

            // J1
            client1Socket = serverSocket.accept();
            System.out.println("Joueur 1 connecte " + client1Socket);
            out1 = new ObjectOutputStream(client1Socket.getOutputStream());
            in1 = new ObjectInputStream(client1Socket.getInputStream());            
            String player1Name = (String) in1.readObject();
            System.out.println("Joueur 1 connecté: " + player1Name);
            out1.writeObject("Vous etes connecte au serveur, en attente du joueur 2");

            // J2
            client2Socket = serverSocket.accept();
            System.out.println("Joueur 2 connecte " + client2Socket);
            out2 = new ObjectOutputStream(client2Socket.getOutputStream());
            in2 = new ObjectInputStream(client2Socket.getInputStream());
            
            String player2Name = (String) in2.readObject();;
            System.out.println("[CONNEXION] Joueur 1 connecté: " + player1Name);
            out2.writeObject("Vous etes connecte au serveur, joueur 1 est connecte");
            
            serverSocket.close(); //2 connexions uniquement
            System.out.println("Les 2 joueurs sont connectes");
            
            int hp = r.nextInt(40) + 110;
            int atk = r.nextInt(9) + 21;
            int def = r.nextInt(10) + 16;
            int intcoins = r.nextInt(30) + 60;
            
            Hero hero1 = new Hero(player1Name, hp,atk, def,intcoins);
            Hero hero2 = new Hero(player2Name, hp,atk, def,intcoins);

            int scoreJ1 = 0;
            int scoreJ2 = 0;
            
            for (int manche = 1; manche <= 5; manche++) {
                out1.writeObject("Debut de la partie");
                out2.writeObject("debut de la partie");
                
                horsCombat(hero1, hero2);
                lancerCombat(hero1, hero2);

            }
            
       

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void horsCombat(Hero hero1, Hero hero2) throws IOException {
        //Actions realisable avant le 1er combat et entre chaques combats
        try{
            Marchand marchand1 = new Marchand("marchand1");
            Marchand marchand2 = new Marchand("marchand2");
            marchand1.generateInventory();
            marchand2.setInventory(marchand1.getObjects());

            out1.writeObject(hero1);
            out2.writeObject(hero2);
            
            //déroulé commme pour testPVE
        } catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
    
    private void lancerCombat(Hero hero1, Hero hero2) {
        //comme ds test PVE mais avec kes 2 joueurs
    }
}