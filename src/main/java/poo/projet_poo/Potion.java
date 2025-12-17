/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

import java.io.Serializable;

/**
 *
 * @author ylanl
 */
public class Potion extends Objet implements Serializable {

    
    private int hpRestore;

    public Potion(int prix, int val){
        String tmp = "Bassine des cieux";
        if (val < 10) {
            tmp = "Fiole de soin";
        } else if (val < 20) {
            tmp = "Gourde revigorante";
        } else if (val < 40) {
            tmp = "Tonneau beni";
        }
        super(tmp, prix);
        this.hpRestore = val;
    }
    
    public Potion(Potion potionACopier){
        super(potionACopier);
        this.hpRestore = potionACopier.hpRestore;
    }
    
    
    public int getHpRestore(){
        return this.hpRestore;
    }
    
    @Override
    public void printCarac(){
        System.out.println(this.name + ", restaure " + this.hpRestore + " hp, prix : " + this.price);
    }
}
