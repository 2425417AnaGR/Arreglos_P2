/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglos_p2;

/**
 *
 * @author anare
 */
public class Arreglos_P2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int[] arreglo1 = {10, 20, 30, 40, 50}; 
        System.out.println(arreglo1.length);
        System.out.println(arreglo1[2]);
        
        int[] arreglo2 = new int [5]; 
        System.out.println(arreglo2.length);
        arreglo2[0] = 10;
        arreglo2[1] = 20;
        arreglo2[2] = 30;
        arreglo2[3] = 40;
        arreglo2[4] = 50;
        
        System.out.println(arreglo2[4]);
        
        String[] arreglo3 = {"Hola", "Hello", "Hi", "Haloo", "Holis"}; 
        System.out.println(arreglo3.length);
        arreglo3[0] = "Hola";
        arreglo3[1] = "Hello";
        arreglo3[2] = "Hi";
        arreglo3[3] = "Haloo";
        arreglo3[4] = "Holis";
        System.out.println(arreglo3[1]);
        
        float[] arreglo4 ={60f, 70f, 80f, 90f, 100f};
        System.out.println(arreglo4.length);
        arreglo4[0] = 60f;
        arreglo4[1] = 70f;
        arreglo4[2] = 80f;
        arreglo4[3] = 90f;
        arreglo4[4] = 100f;
         System.out.println(arreglo4[2]);
        
        boolean[] arreglo5 = {true, false, true, false, true};
        System.out.println(arreglo5.length);
        arreglo5[0] = true;
        arreglo5[1] = false;
        arreglo5[2] = true;
        arreglo5[3] = false;
        arreglo5[4] = true;
         System.out.println(arreglo5[2]);
    }
    
}
