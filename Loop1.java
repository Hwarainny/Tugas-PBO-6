/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */

public class Loop1 {
    public static boolean Prima(int n){
    if(n <= 1) return false;
    for(int i = 2; i <= Math.sqrt(n); i++){
        if(n % i == 0) return false;
    }
    return true;
}
    public static void main(String[] args){
        System.out.println("Bilangan Prima dan bukan Prima :");
        for(int j = 0; j <= 20; j++){
            if(Prima(j)){
                System.out.println(j + " adalah bilangan Prima");
            }else{
                System.out.println(j + " bukan bilangan Prima");
            }
        }
        
        System.out.println("\nBilangan Ganjil dan Genap :");
        int k = 0;
        while(k < 20){
            if(k % 2 == 0){
                System.out.println(k + " adalah bilangan Genap");
            } else{
                System.out.println(k + " adalah bilangan Ganjil");
            }
            k++;
        }
        
        System.out.println("\nHuruf Z - A :");
        char huruf = 'Z';
        do{
            System.out.print(huruf + " ");
            huruf--;
        }while (huruf >= 'A');
        System.out.println("\n");
        
        System.out.println("- Lagu anak ayam turun 3 -");
        int a = 3;
        for(int l = a; l > 0; l--){
            if(l > 1){
                System.out.println("Anak ayam turunlah " + l);
                System.out.println("Mati satu tinggal lah " + (l - 1));
            } else {
                System.out.println("Anak ayam turunlah 1");
                System.out.println("Mati satu tinggal induknya");
            }
        }
    }
}