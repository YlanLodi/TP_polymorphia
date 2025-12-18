/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package poo.projet_poo;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;


/**
 *
 * @author ylanl
 */
public class Test_PVE {

    public static void main(String[] args) {
    Random r = new Random();
    Scanner sc = new Scanner(System.in);

    Hero hero = new Hero("Javalt de Riv", r.nextInt(30) + 80, 
                         r.nextInt(7) + 18, r.nextInt(5) + 15,
                         r.nextInt(15) + 60);

    Marchand marchand = new Marchand("Marchand");

    System.out.println("Bienvenue " + hero.getName());

    while (hero.getHp() > 0) {

        horsCombat(hero, marchand);

        Monstre monstre = null;
        int typeMonstre = r.nextInt(3); // 0=Loup, 1=Zombie, 2=Dragon
        switch(typeMonstre) {
            case 0:
                monstre = new Loup(r.nextInt(20) + 20, r.nextInt(10) + 10, r.nextInt(40) + 40);
                break;
            case 1:
                monstre = new Zombie(r.nextInt(20) + 15, r.nextInt(10) + 15, r.nextInt(60) + 10);
                break;
            case 2:
                monstre = new Dragon(r.nextInt(15) + 30, r.nextInt(5) + 15, r.nextInt(10) + 60);
                break;
        }
        
        ArrayList<Objet> drops = new ArrayList();
        double chance = Math.random();
        
        if (chance < 0.1) {
            Materia mat = new Materia(19 + (int)((r.nextDouble() - 0.5) * 10));
            drops.add(mat);
        } else if (chance >= 0.09 && chance < 0.16) {
            boolean isOffensif = Math.random() < 0.6;
            int valeur = 1 + (int)((isOffensif ? 80 : 50) * Math.pow(Math.random(), 2.8));
            int sortPrix = (int)(15 + valeur * (isOffensif ? 1.1 : 0.9)
                + Math.max(0, valeur - (isOffensif ? 35 : 25)) * 1.6
                + (Math.random() - 0.5) * 10);
            drops.add(new Sort(sortPrix, isOffensif, valeur));
        }

        lancerCombat(hero, monstre);

        if (hero.getHp() > 0) {
            int coins = r.nextInt(14) + 12; // entre 12 et 25
            hero.addIntcoins(coins);
            System.out.println("Bravo vous avez gagne le combat");
            System.out.println("Vous avez gagne " + coins + " pieces");
            if(drops.isEmpty()){
                System.out.println("Aucun objet récupéré");
            } else {
                System.out.println("Vous avez recupere les objets suivants :");
                for (Objet obj : drops) {
                    hero.addObject(obj);
                    obj.printCarac();
                }
            }
        }

        if (hero.getHp() <= 0) {
            System.out.println("Fin de la partie vous etes mort");
            break;
        }
    }
}
    
    public static void lancerCombat(Hero hero, Monstre monstre){
        System.out.println();
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int tour = r.nextInt(2) + 1; // 1 :tour du hero, 2 : tour du monstre
        
        int cooldownPotion = 0;
        int cooldownSort = 0;
        
        int vieMaxMonstre = monstre.getHp();
        while(hero.getHp() > 0 && monstre.getHp() > 0){
            System.out.println();
            System.out.println("PV Hero: " + hero.getHp() + "/" + hero.getMaxHp() + " | PV Monstre: " + monstre.getHp() + "/" + vieMaxMonstre);
            System.out.println("Def Hero: " + hero.getTotDef() + " Def Monstre : " + monstre.getDefVal() );
            System.out.println("Atk Hero: " + hero.getTotAtk() + " ATK Monstre : " + monstre.getAtkVal() );

            if(tour == 1){
                hero.setPare(false);
                
                System.out.println("tour du joueur");
                
                if (cooldownPotion > 0){
                    cooldownPotion--;
                }

                if (cooldownSort > 0){
                    cooldownSort--;
                }
                
                boolean actionValide = false;
                
                while(!actionValide){
                    System.out.println();
                    System.out.println("Actions : 1. Attaquer | 2. Parer | 3. Potion | 4. Sort, choix :  ");
                    System.out.println();
                    
                    if (!sc.hasNextInt()) {
                        sc.next();
                        continue; 
                    }
                    
                    int choix = sc.nextInt();
                    
                    switch (choix) {
                    case 1: // Attaque
                        int dmgOn2 = monstre.encaisser(hero.getTotAtk());
                        System.out.println("vous avez inflige " + dmgOn2 + " degats");
                        actionValide = true;
                        break;

                    case 2: // Parer
                        hero.setPare(true);
                        actionValide = true;
                        break;
                        
                    case 3 : // Conso potion, voir si cd, ouverture inv popo
                        if (cooldownPotion > 0) {
                            System.out.println("Impossible ! Potion en recharge.");
                            break;
                        }
                        
                        ArrayList<Potion> potionsDisponibles = new ArrayList<>();
                        for (Objet obj : hero.getInventory()) {
                            if (obj instanceof Potion) {
                                potionsDisponibles.add((Potion) obj);
                            }
                        }

                        if (potionsDisponibles.isEmpty()) {
                            System.out.println("Aucune potion dans l'inventaire.");
                            continue; 
                        }

                        System.out.println("Liste de vos potions :");
                        for (int i = 0; i < potionsDisponibles.size(); i++) {
                            System.out.println((i + 1) + ". " + potionsDisponibles.get(i).getName());
                        }
                        System.out.println("Selectionner une potion (0 pour retour) : ");
                        
                        if (!sc.hasNextInt()) {
                            sc.next();
                            continue; 
                        }

                        int input = sc.nextInt();

                        if (input == 0) {
                            continue;
                        }
                        System.out.println();
                        try {
                            int potionIdx = input - 1; 

                            if (potionIdx >= 0 && potionIdx < potionsDisponibles.size()) {
                                Potion potionChoisie = potionsDisponibles.get(potionIdx);

                                hero.utiliserPotion(potionChoisie);
                                System.out.println("Vous avez bu " + potionChoisie.getName() + ", + " 
                                        + potionChoisie.getHpRestore() +" hp" );

                                cooldownPotion = 2;
                                actionValide = true;
                            } else {
                                System.out.println("Numero de potion invalide.");
                            }
                        } catch (Exception e) {
                            System.out.println("Saisie invalide .");
                        }
                        break;
                    case 4: // Lancer un sort, voir si cd, ouverture inventaire de sort
                        if (cooldownSort > 0) {
                            System.out.println("Impossible ! Sort en recharge.");
                            break;
                        }
                        
                        ArrayList<Sort> sortDisponibles = new ArrayList<>();
                        for (Objet obj : hero.getInventory()) {
                            if (obj instanceof Potion) {
                                sortDisponibles.add((Sort) obj);
                            }
                        }
                        if (sortDisponibles.isEmpty()) {
                            System.out.println("Aucun sort dans l'inventaire.");
                            continue; 
                        }

                        System.out.println("Liste de vos sorts :");
                        for (int i = 0; i < sortDisponibles.size(); i++) {
                            System.out.println((i + 1) + ". " + sortDisponibles.get(i).getName());
                        }
                        System.out.println("Selectionner un sort (0 pour retour) : ");
                        
                        if (!sc.hasNextInt()) {
                            sc.next();
                            continue; 
                        }

                        int answer = sc.nextInt();

                        try {
                            int sortIdx = answer - 1; 

                            if (sortIdx >= 0 && sortIdx < sortDisponibles.size()) {
                                Sort sortChoisi = sortDisponibles.get(sortIdx);

                                hero.lancerSort(sortChoisi, monstre);
                                System.out.println("Vous avez utilise " + sortChoisi.getName());

                                cooldownSort = 2;
                                actionValide = true;
                            } else {
                                System.out.println("Numero de potion invalide.");
                            }
                        } catch (Exception e) {
                            System.out.println("Saisie invalide .");
                        }
                        break;
                    }
                }
                tour = 2;
            } else {
                System.out.println();
                System.out.println("tour du monstre");
                int dmgOn1 = hero.encaisser(monstre.getAtkVal());
                System.out.println("Le monstre vous a infliger " + dmgOn1 + " degats");
                tour = 1;              
            }
        }
    }
    
    public static void horsCombat(Hero hero, Marchand marchand) {
        //Actions realisable avant le 1er combat et entre chaques combats
        marchand.generateInventory();
        Scanner sc = new Scanner(System.in) ;
        boolean quitter = false;

        while (!quitter) {
            System.out.println();
            System.out.println("------------ Menu Hors-Combat------------ ");
            System.out.println("vous avez " + hero.getIntcoins() + " intcoins");
            System.out.println("1. Ouvrir le shop du marchand");
            System.out.println("2. Consommer une potion");
            System.out.println("3. Ameliorer une arme ou une armure");
            System.out.println("4. Consulter votre inventaire");
            System.out.println("5. Equiper de l'equipement");
            System.out.println("6. Quitter (passer au prochain combat)");

            System.out.print("Faites un choix : ");
            if (!sc.hasNextInt()) {
                sc.next();
                continue;
            }
            int choix = sc.nextInt();

            switch (choix) {
                case 1: // Shop
                    marchand.displayShop();
                    System.out.println("vous avez " + hero.getIntcoins() + " intcoins");
                    System.out.println("Selectionner un objet a acheter (0 pour retour) :");
                    if (!sc.hasNextInt()) {
                        sc.next();
                        break;
                    }
                    int objIdx = sc.nextInt() - 1;
                    if (objIdx == -1){
                        break;
                    }
                    if (objIdx < marchand.getObjects().size()) {
                        Objet objet = marchand.getObjects().get(objIdx);
                        if (hero.getIntcoins() >= objet.getPrice()) {
                            hero.addObject(objet);
                            hero.removeIntcoins(objet.getPrice());
                            System.out.println("Vous avez achete : " + objet.getName());
                            marchand.getObjects().remove(objIdx);
                        } else {
                            System.out.println("Pas assez de pieces !");
                        }
                    } else {
                        System.out.println("Choix invalide.");
                    }
                    break;

                case 2: // Consommer potion
                    ArrayList<Potion> potions = new ArrayList<>();
                    for (Objet obj : hero.getInventory()) {
                        if (obj instanceof Potion) potions.add((Potion) obj);
                    }
                    if (potions.isEmpty()) {
                        System.out.println("Aucune potion dans votre inventaire.");
                        break;
                    }
                    int i = 1;
                    System.out.println("Vos potions :");
                    for (Potion potion : potions) {
                        System.out.print(i + ". ");
                        potion.printCarac();
                    }
                    System.out.println("Selectionner une potion à utiliser (0 pour retour) :");
                    if (!sc.hasNextInt()) { sc.next(); break; }
                    int potionIdx = sc.nextInt() - 1;
                    if (potionIdx == -1) break;
                    if (potionIdx < potions.size()) {
                        hero.utiliserPotion(potions.get(potionIdx));
                        System.out.println("Vous avez utilise : " + potions.get(potionIdx).getName());
                        hero.getInventory().remove(potions.get(potionIdx));
                    } else {
                        System.out.println("Choix invalide.");
                    }
                    break;

                case 3: // Ameliorer equipement avec Materia
                    System.out.println();
                    ArrayList<Materia> materias = new ArrayList<>();
                    for (Objet obj : hero.getInventory()) {
                        if(obj instanceof Materia) {
                            materias.add((Materia) obj);
                        }
                    }

                    if (materias.isEmpty()) {
                        System.out.println("Aucune materia disponible pour ameliorer votre equipement.");
                        break;
                    } else {
                        System.out.println("Vous avez " + materias.size() + " materia(s) disponible(s).");
                    }

                    Arme armeEq = hero.getArmeEquipee();
                    Armure armureEq = hero.getArmureEquipee();

                    System.out.println();
                    System.out.println("equipements actuellement equipes :");
                    if (armeEq != null) {
                        armeEq.printCarac();
                    } else {
                        System.out.println("Aucune arme n'est actuellement equipee.");
                    }

                    if (armureEq != null) {
                        armureEq.printCarac();
                    } else {
                        System.out.println("Aucune armure n'est actuellement equipee.");
                    }

                    System.out.println();
                    System.out.println("votre inventaire :");
                    ArrayList<Objet> inv = new ArrayList<>();
                    int cpt = 1;
                    for (Objet obj : hero.getInventory()) {
                        if(obj instanceof Arme || obj instanceof Armure){
                            inv.add(obj);
                            System.out.print(cpt + ", ");
                            obj.printCarac();
                            cpt++;
                        }
                    }

                    System.out.println("Selectionnez un equipement à ameliorer (0 pour retour) :");
                    if (!sc.hasNextInt()) { 
                        sc.next(); 
                        break;
                    }
                    int input = sc.nextInt() - 1;

                    if (input == -1) break;
                    
                    System.out.println("debug-----");
                    System.out.println(input);
                    for (Objet obj : hero.getInventory()){
                        System.out.println(obj.getName());
                    }
                    

                    if (input < inv.size()) {
                        Objet obj = inv.get(input);

                        Materia mat = materias.get(0);
                        hero.getInventory().remove(mat);

                        if (obj instanceof Arme) {
                            ((Arme) obj).upgradeWeapon();
                            System.out.println(obj.getName() + " a ete amelioree");
                        } else if (obj instanceof Armure) {
                            ((Armure) obj).upgradeArmor();
                            System.out.println(obj.getName() + " a ete amelioree");
                        }
                    } else {
                        System.out.println("Choix invalide.");
                    }

                    break;


                case 4: // Inventaire
                    System.out.println();
                    System.out.println("-----------Votre inventaire-------------");
                    for (Objet obj : hero.getInventory()) {
                        obj.printCarac();
                    }
                    break;
                    
                case 5: // equiper un equipement
                    ArrayList<Arme> armes = new ArrayList<>();
                    ArrayList<Armure> armures = new ArrayList<>();

                    for (Objet obj : hero.getInventory()) {
                        if (obj instanceof Arme) armes.add((Arme) obj);
                        else if (obj instanceof Armure) armures.add((Armure) obj);
                    }

                    if (armes.isEmpty() && armures.isEmpty()) {
                        System.out.println("Vous n'avez aucun equipement dans votre inventaire");
                        break;
                    }
                    System.out.println();
                    System.out.println("Objets actuellements equipes :");
                    if(hero.getArmeEquipee() != null){
                        System.out.print("Arme equipee : ");
                        hero.getArmeEquipee().printCarac();
                    } else {
                        System.out.println("Aucune arme actuellement equipee :");
                    }
                    
                    if(hero.getArmureEquipee() != null){
                        System.out.print("Armure equipee : ");
                        hero.getArmureEquipee().printCarac();
                    } else {
                        System.out.println("Aucune armure actuellement equipee :");
                    }
                    
                    System.out.println();
                    System.out.println("Votre inventaire d'equipements :");
                    int index = 1;
                    for (Arme a : armes) {
                        System.out.print(index + ". ");
                        a.printCarac();
                        index++;
                    }
                    for (Armure a : armures) {
                        System.out.print(index + ". ");
                        a.printCarac();
                        index++;
                    }

                    System.out.println("Selectionnez un equipement a equiper (0 pour retour) :");
                    if (!sc.hasNextInt()) { sc.next(); break; }
                    int equipIdx = sc.nextInt() - 1;
                    if (equipIdx == -1) break;

                    if (equipIdx >= 0 && equipIdx < (armes.size() + armures.size())) {
                        if (equipIdx < armes.size()) {
                            Arme armeChoisie = armes.get(equipIdx);
                            hero.setArmeEquipee(armeChoisie);
                            System.out.println("Vous avez equipe l arme : " + armeChoisie.getName());
                        } else {
                            Armure armureChoisie = armures.get(equipIdx - armes.size());
                            hero.setArmureEquipee(armureChoisie);
                            System.out.println("Vous avez equipe l armure : " + armureChoisie.getName());
                        }
                    } else {
                        System.out.println("Choix invalide.");
                    }
                    break;
                case 6:
                    quitter = true;
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        }
    }
}
    
