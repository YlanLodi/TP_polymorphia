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
public class TypeArme {
    
    public static final TypeArme ARC = new TypeArme("arc");
    public static final TypeArme EPEE = new TypeArme("epee");
    public static final TypeArme HACHE = new TypeArme("hache");
    
    public static final TypeArme[] TPARMES = {ARC, EPEE, HACHE};
    
    private String lib;
    //arc, hache, epee
    //Comme on a pas vraiment de différence, on peut faire comme ca
    
    public TypeArme(String lib){
        this.lib = lib;
    }
    
    public String getLib(){
        return this.lib;
    }
    
    public String getNomArme(int val){
        switch (this.lib.toLowerCase()) {

        case "hache":
            if (val < 10) return "Hache emoussee";
            else if (val < 20) return "Hache de bataille";
            else if (val < 30) return "Hache d elite nordique";
            else if (val < 40) return "Hache du berserker";
            else return "Hache du Destructeur des Mondes";

        case "arc":
            if (val < 10) return "Arc de bois souple";
            else if (val < 20) return "Arc du pisteur";
            else if (val < 30) return "Arc superieur";
            else return "Arc Celeste";

        case "epee":
            if (val < 10) return "Epee de soldat";
            else if (val < 20) return "Epee longue affutee";
            else if (val < 30) return "Epee runique";
            else return "Lame eternelle";

        default:
            return "Arme inconnue";
        }
    }
}
