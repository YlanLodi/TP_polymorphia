/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public class Armure extends Objet {
    
    private int defValue;
    
    public Armure(int prix, int val){
        String tmp ="Plastron ecaille de dragon";
        if (val < 5) {
            tmp = "Tunique integrale";
        } else if (val < 9) {
            tmp = "Cote de maille";
        } else if (val < 15) {
            tmp = "Armure du chevalier";
        } else if (val < 20) {
            tmp = "Cuirasse forgee";
        }
        super(tmp, prix);
        this.defValue = val;
    }
    
    public Armure(Armure armureACopier) {
        super(armureACopier);
        this.defValue = armureACopier.defValue;
    }
    
    public int getDefVal(){
        return this.defValue;
    }
    
    public void upgradeArmor(){
        this.defValue = (int) (this.defValue * 1.05);
    }
  
    @Override
    public void printCarac(){
        System.out.println("Armure - " + this.name + ", valeur de defense : " + this.defValue + ", prix : " + this.price);
    }
}
