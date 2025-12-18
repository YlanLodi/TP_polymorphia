/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author ylanl
 */
public class Marchand extends Personnage {
    private ArrayList<Objet> objects;
   
    
    public Marchand(String nom){
        this.name = nom;
        this.objects = new ArrayList<>();
        this.hp = 0;
        this.atkValue = 0;
        this.defValue = 0;
        }
    
    public ArrayList<Objet> getObjects(){
        return this.objects;
    }
    
    public void addObject(Objet obj){
        this.objects.add(obj);
    } 
    
    public void generateInventory(){
        Random r = new Random();
        
        int nbItems = r.nextInt(5) + 7; 
        
        for (int i = 0; i < nbItems; i++) {
            int type = r.nextInt(5);
            
            Objet newItem = null;

            switch (type) {
                case 0: // Arme
                    int valeurAtk = (int)(5 + 35 * Math.pow(Math.random(), 2.5));
                    int armePrix = (int)(10 + valeurAtk * 1.3 + Math.max(0, valeurAtk - 25) * 1.5
                        + (Math.random() - 0.5) * 10);
                    newItem = new Arme(valeurAtk, armePrix, TypeArme.TPARMES[r.nextInt(TypeArme.TPARMES.length)]);
                    break;
                    
                case 1: // Armure
                    int valeurDef = (int)(5 + 35 * Math.pow(Math.random(), 2.5));
                    int armurePrix = (int)(5 + valeurDef * 1.4 + Math.max(0, valeurDef - 18) * 1.6
                        + (Math.random() - 0.5) * 8);

                    newItem = new Armure(armurePrix, valeurDef);
                    break;
                    
                case 2: // Potion
                    
                    int valeurPotion = (int)( 5 + 45 * Math.pow(Math.random(), 2.5));
                    int potionPrix = (int)(6 + valeurPotion * 0.9 + Math.max(0, valeurPotion - 25) * 0.5);

                    newItem = new Potion(potionPrix, valeurPotion);
                    break;
                    
                case 3: // Sort
                    boolean isOffensif = Math.random() < 0.6;
                    int valeur = 1 + (int)((isOffensif ? 80 : 50) * Math.pow(Math.random(), 2.8));
                    int sortPrix = (int)(10 + valeur * (isOffensif ? 1.2 : 0.8));

                    newItem = new Sort(sortPrix, isOffensif, valeur);
                    break;
                case 4: // Materia
                    int prixBase = 19;
                    newItem = new Materia((int)(prixBase + (Math.random() - 0.5) * 10));
                    break;
            }

            if (newItem != null) {
                this.objects.add(newItem);
            }
        }
    }
        
    @Override
    public int encaisser(int value){
        System.out.println("action impossible");
        return 0;
    }
    
    @Override
    public void removeHp(int qtt){
        }

        public void displayShop() {
        System.out.println("--------------------------------------------------------------");
        System.out.println("                  Objets du marchand                          ");
        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < this.objects.size(); i++) {
            Objet obj = this.objects.get(i);
            System.out.print(i + 1 + ". ");
            obj.printCarac();
        }

        System.out.println("--------------------------------------------------------------");
    }
        
    public void setInventory(ArrayList<Objet> inv){
        this.objects = new ArrayList<>();
        for (Objet obj : inv) {

            if (obj instanceof Arme) {
                this.objects.add(new Arme((Arme) obj));

            } else if (obj instanceof Armure) {
                this.objects.add(new Armure((Armure) obj));

            } else if (obj instanceof Sort) {
                this.objects.add(new Sort((Sort) obj));

            } else if (obj instanceof Potion) {
                this.objects.add(new Sort((Sort) obj));

            } else if (obj instanceof Materia) {
                this.objects.add(new Sort((Sort) obj));

            } 
        }
    }


}
