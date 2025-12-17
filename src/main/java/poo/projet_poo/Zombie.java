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
public class Zombie extends Monstre {
    public Zombie(int atkValue, int defValue, int hp) {
        this.atkValue = atkValue;
        this.defValue = defValue;
        this.hp = hp;
        this.recompenses = new ArrayList<>();
    }
}
