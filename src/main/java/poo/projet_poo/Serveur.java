/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

import java.io.*;
import java.net.*;
import java.util.Random;
import java.util.ArrayList;

/**
 *
 * @author ylanl
 */
public class Serveur implements Runnable {
    private ServerSocket serverSocket;
    private Socket client1Socket;
    private Socket client2Socket;
    private ObjectOutputStream out1;
    private ObjectOutputStream out2;
    private ObjectInputStream in1;
    private ObjectInputStream in2;

    
    @Override
    public void run(){
        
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

    private void horsCombat(Hero hero1, Hero hero2) throws IOException, ClassNotFoundException {
        //Actions realisable avant le 1er combat et entre chaques combats
        //Ajouter le fait que la phase hors combat dure un certain temps 
        try{
            Marchand marchand1 = new Marchand("marchand1");
            Marchand marchand2 = new Marchand("marchand2");
            marchand1.generateInventory();
            marchand2.setInventory(marchand1.getObjects());

            
            
            
            long temps_depart = System.currentTimeMillis();
            long duree = 180000;
            boolean fini = false;
            while((temps_depart - System.currentTimeMillis()) < duree || fini){
                //  thread par jour pour la phase de préparation
                
                
            }
            //récupération des actions
            
        } catch(Error e){
            e.printStackTrace();
        }
        
    }
    
    private void horsCombatParralle(ObjectOutputStream out, ObjectInputStream in, Hero hero, Marchand marchand) throws IOException, ClassNotFoundException {
        //Actions realisable avant le 1er combat et entre chaques combats
        //Ajouter le fait que la phase hors combat dure un certain temps 
        try{
            out1.writeObject(hero);
            
            out1.writeObject(marchand);
            
            long temps_depart = System.currentTimeMillis();
            long duree = 180000;
            boolean fini = false;
            while((temps_depart - System.currentTimeMillis()) < duree || fini){
                int action = (int) in1.readObject();
                switch(action){
                    case 1:
                        int objSelected = (int) in1.readObject();
                        if (objSelected < marchand.getObjects().size()) {
                            Objet objet = marchand.getObjects().get(objSelected);
                            if (hero.getIntcoins() >= objet.getPrice()) {
                                hero.addObject(objet);
                                hero.removeIntcoins(objet.getPrice());
                                marchand.getObjects().remove(objSelected);
                                out.writeObject("ACHAT_SUCCES");
                                out.writeObject(hero);
                                out.writeObject(marchand);
                            } else {
                                out.writeObject("PAS_ASSEZ_INTCOINS");
                            }        
                        } else {
                            out.writeObject("COMMANDE_INVALIDE");
                        }
                                            
                        break;
                        
                    case 2:
                        int potionSelected = (int) in1.readObject() - 1;
                        
                        ArrayList<Potion> potions = new ArrayList<>();
                        for (Objet obj : hero.getInventory()) {
                            if (obj instanceof Potion) potions.add((Potion) obj);
                        }
                        if (potionSelected < potions.size() && potionSelected > 0) {
                            hero.utiliserPotion(potions.get(potionSelected));
                            hero.getInventory().remove(potions.get(potionSelected));
                            out.writeObject("CONSO_POTION_OK");
                            out.writeObject(hero);
                            out.writeObject(marchand);
                        } else {
                            out.writeObject("COMMANDE_INVALIDE");
                        }                        
                        break;
                        
                    case 3:
                        int armSelected = (int) in1.readObject() - 1;

                        ArrayList<Materia> materias = new ArrayList<>();
                        for (Objet obj : hero.getInventory()) {
                            if(obj instanceof Materia) {
                                materias.add((Materia) obj);
                            }
                        }
                        
                        if(materias.size() < 0){
                            out.writeObject("COMMANDE_INVALIDE");
                            break;
                        }
                        
                        ArrayList<Objet> inv = new ArrayList<>();
                        for (Objet obj : hero.getInventory()) {
                            if(obj instanceof Arme || obj instanceof Armure){
                                inv.add(obj);
                            }
                        }
                        
                        if(armSelected < inv.size() && armSelected > 0){
                            Objet obj = inv.get(armSelected);
                            Materia mat = materias.get(0);
                            hero.getInventory().remove(mat);
                            if (obj instanceof Arme) {
                                ((Arme) obj).upgradeWeapon();
                            } else if (obj instanceof Armure) {
                                ((Armure) obj).upgradeArmor();
                            }
                            out.writeObject("UPGRADE_OK");
                            out.writeObject(hero);
                            out.writeObject(marchand);
                        } else {
                            out.writeObject("COMMANDE_INVALIDE");
                        }                   
                                                
                        break;
                    case(4):
                        //Consultation de l'inventaire, ne rien faire
                        break;
                    case(5):
                        int equipSelection = (int) in1.readObject() - 1;
                        
                        ArrayList<Arme> armes = new ArrayList<>();
                        ArrayList<Armure> armures = new ArrayList<>();

                        for (Objet obj : hero.getInventory()) {
                            if (obj instanceof Arme) armes.add((Arme) obj);
                            else if (obj instanceof Armure) armures.add((Armure) obj);
                        }
                        
                        if(equipSelection < 0){
                            out.writeObject("COMMANDE_INVALIDE");
                            break;
                        }
                        
                        if(equipSelection >= armes.size()){
                            if(equipSelection > armes.size() + armures.size() -1){
                                out.writeObject("COMMANDE_INVALIDE");
                                break;
                            } else {
                                Arme armeChoisie = armes.get(equipSelection + armes.size() - 1);
                                hero.setArmeEquipee(armeChoisie);
                            }
                        } else {
                            Armure armureChoisie = armures.get(armes.size() - 1);
                            hero.setArmureEquipee(armureChoisie);
                        }
                        out.writeObject("UPGRADE_OK");
                        out.writeObject(hero);
                        out.writeObject(marchand);
                        break;
                    case(6):
                        fini = true;
                        break;
                }
            }
            
        } catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
    
    private void lancerCombat(Hero hero1, Hero hero2) {
        //comme ds test PVE mais avec kes 2 joueurs
    }
}