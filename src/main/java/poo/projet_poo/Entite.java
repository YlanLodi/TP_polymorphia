/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public abstract class Entite {
    protected int atkValue;
    
    protected int defValue;
    
    protected int hp;
    
    public int getHp(){
        return this.hp;
    }
    
    public int getDefVal(){
        return this.defValue;
    }
    
    public int getAtkVal(){
        return this.atkValue;
    }
    
    abstract public int encaisser(int valAtk);
    
    abstract public void removeHp(int qtt);

}
