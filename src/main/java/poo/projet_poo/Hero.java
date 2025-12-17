/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

import java.util.ArrayList;

/**
 *
 * @author ylanl
 */
public class Hero extends Personnage {
    private int hp;
    
    private int maxHp;
    
    private int atkValue; 
    
    private int defValue;
    
    private int intcoins;
    
    private ArrayList<Objet> inventory;
    
    private Arme armeEquipee;
    
    private Armure armureEquipee;
    
    private boolean pareAtk;
    
    public Hero(String nom, int maxhp, int atk, int def, int intcoins){
        this.name = nom;
        this.hp = maxhp;
        this.maxHp = maxhp;
        this.atkValue = atk;
        this.defValue = def;
        this.intcoins = intcoins;
        this.inventory = new ArrayList<>();
        this.armeEquipee = null;
        this.armureEquipee = null;
        this.pareAtk = false;
        
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getHp(){
        return this.hp;
    }
    
    public int getMaxHp(){
        return this.maxHp;
    }
    
    public int getAtkVal(){
        return this.atkValue;
    }
    
    public int getDefVal(){
        return this.defValue;
    }
    
    public int getIntcoins(){
        return this.intcoins;
    }
    
    public boolean getPare(){
        return this.pareAtk;
    }
    
    public void addIntcoins(int nbCoins){
        this.intcoins = this.intcoins + nbCoins;
    }
    
    public void removeIntcoins(int nbCoins){
        this.intcoins = this.intcoins - nbCoins;
    }
    
    public void setAtkVal(int val){
        this.atkValue = val;
    }
    
    public void setDefVal(int val){
        this.defValue = val;
    }
    
    public void addHp(int qtt){        
        if(this.hp + qtt > this.maxHp){
            this.hp = this.maxHp;
        } else {
            this.hp = this.hp + qtt;
        }
    }
    
    public void setPare(boolean b){
        this.pareAtk = b;
    }
    
    @Override
    public void removeHp(int qtt){
        if(this.hp - qtt < 0){
            this.hp = 0;
        } else {
            this.hp = this.hp - qtt;
        }
    }
    
    public void setMaxHp(int maxHp){
        this.maxHp = maxHp;
    }
    
    public void utiliserPotion(Potion potion){
        this.addHp(potion.getHpRestore());
        this.inventory.remove(potion);
    }
    
    public int getTotAtk(){
        if(this.armeEquipee != null){
            return this.atkValue + this.armeEquipee.getAtkValue();
        }
        return this.atkValue;
    }
    
    public int getTotDef(){
        if(this.armureEquipee != null){
            return this.defValue + this.armureEquipee.getDefVal(); 
        }
        return this.defValue;
    }
    
    public void lancerSort(Sort sort, Entite entite){
        if(sort.isSortOffensif()){
           entite.encaisser(sort.getValue());
        }else{
            this.defValue = (this.defValue + sort.getValue());
        }
    }
    
    @Override
    public int encaisser(int valAtk){
        if (valAtk*1.4 < this.defValue){
            this.removeHp(((int) valAtk/2));
            return((int) valAtk/2);
        }
        if (valAtk*1.7 < this.defValue){
            return 0;
        } 
        
        this.removeHp(valAtk);
        return valAtk;
    }
    
    public ArrayList<Objet> getInventory(){
        return this.inventory;
    }
    
    public void addObject(Objet obj) {
        if (obj != null) {
            this.inventory.add(obj);
        }
    }
        
    public void setArmeEquipee(Arme arme) {
        armeEquipee = arme;
    }

    public Arme getArmeEquipee() {
        return this.armeEquipee;
    }

    public void setArmureEquipee(Armure armure) {
        this.armureEquipee = armure;
    }

    public Armure getArmureEquipee() {
        return this.armureEquipee;
    }
}

