/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public class Sort extends Objet {
    private boolean isOffensif;
    //Si true, inflige dégat si false augmente shield
    
    private int value;
    
    public Sort(int prix, boolean isOffensif, int val){
        String nom;

        if (isOffensif) {
            if (val < 25){
                nom = "Pichenette astrale";
            } else if (val < 45) {
                nom = "Chute de pierre";
            } else {
                nom = "Boule de feu";
            }
        } else {
            if (val < 15){
                nom = "boost defensif mineur";
            } else if (val < 25) {
                nom = "Rempart de brique";
            } else {
                nom = "champs de force";
            }
        }
        super(nom, prix);
        this.isOffensif = isOffensif;
        this.value = val;
    }
    
    public Sort(Sort sortACopier){
        super(sortACopier);
        this.isOffensif = sortACopier.isOffensif;
        this.value = sortACopier.value;
    }
    

    public boolean isSortOffensif(){
        return this.isOffensif;
    }
    
    public int getValue(){
        return this.value;
    }
    
    @Override
    public void printCarac(){
        String util = "sort defensif";
        if(isOffensif){
            util = "sort offensif";
        }
        System.out.println(this.name +" "+ util + ", valeur : " + this.value + ", prix : " + this.price);
    }
    
}
