/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo.projet_poo;

/**
 *
 * @author ylanl
 */
public class Materia extends Objet {
    
    public Materia(int prix){
        super("materia", prix);
    }
    
    public Materia(Materia matACopier){
        super(matACopier);
    }
    
    
    @Override
    public void printCarac(){
        System.out.println("Materia. Permet d'ameliorer l'equipement 1 fois, prix : " + this.price);
    }
}
