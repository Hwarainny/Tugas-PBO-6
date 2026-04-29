/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
public class Loop2 {
    public static void main(String[] args){
        
        System.out.println("Tabel Perkalian 5 x 5");
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print(" " + i * j + "\t");
            }
            System.out.print("\n");
        }
    }
}
