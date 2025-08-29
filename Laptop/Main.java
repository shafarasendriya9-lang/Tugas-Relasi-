/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shafa;

/**
 *
 * @author LKS_2022
 */
public class Main {
    public static void main(String[]argv){
        Processor P = new Processor ("Intel P4",3,1.8);
        Laptop l = new Laptop("Toshiba", P);
        l.tampilData();
        
        //contoh lain membuat objrk
        Laptop l1 = new Laptop("HP", new Processor("AMD Turion",2.2,1.6));
        l1.tampilData();
    }
}
