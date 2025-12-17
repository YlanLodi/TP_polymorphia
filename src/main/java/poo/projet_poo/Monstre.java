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
public abstract class Monstre extends Entite {
    
    protected ArrayList<Objet> recompenses;
    
    @Override
    public void removeHp(int qtt){
        if(this.hp - qtt < 0){
            this.hp = 0;
        } else {
            this.hp = this.hp - qtt;
        }
    }
    
    @Override
    public int encaisser(int valAtk){
        if (valAtk*1.4 < this.defValue){
            this.removeHp(((int) valAtk/2));
            return ((int) valAtk/2);
        }
        if (valAtk*1.7 < this.defValue){
            return 0;
        } 
        
        this.removeHp(valAtk);
        return valAtk;
    }
}
