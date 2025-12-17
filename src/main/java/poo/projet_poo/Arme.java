/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public class Arme extends Objet {
        
    private int atkValue;
    
    private TypeArme type;
    
    public Arme(int prix, int val, TypeArme tp){
        super(tp.getNomArme(val), prix);
        this.atkValue = val;
        this.type = tp;
    }
    
    public Arme(Arme armeACopier) {
        super(armeACopier);
        this.atkValue = armeACopier.atkValue;
        this.type = armeACopier.type;
    }
    
    public int getAtkValue(){
        return this.atkValue;
    }
    
    public String getType(){
        return type.getLib();
    }
    
    public void upgradeWeapon(){
        this.atkValue = (int) (this.atkValue * 1.05);
           
    }
    
    @Override
    public void printCarac(){
        System.out.println(this.type.getLib().toUpperCase() + " - "+ this.name + ", valeur attaque : " + this.atkValue + ", prix : " + this.price);
    }
}
