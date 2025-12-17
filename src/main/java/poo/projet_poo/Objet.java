/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public abstract class Objet {
    protected String name;
    
    protected int price;
    
    public Objet(String nom, int prix){
        this.name = nom;
        this.price = prix;
    }
    
    public Objet(Objet objACopier) {
        this.name = objACopier.name;
        this.price = objACopier.price;
    }
    
    public String getName(){
        return this.name;
    }
    
    public int getPrice(){
        return this.price;
    }
    
    abstract public void printCarac();
    
}
