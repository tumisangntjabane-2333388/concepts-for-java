/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swaping;

/**
 *
 * @author Ntja
 */
public class Swaping {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int x = 10;
        int y = 20;
        
        System.out.print("The value of x: ");
        System.out.println(x);
        System.out.print("The value of y: ");
        System.out.println(y);
        
        x = x + y;
        y = x - y;
        x = x - y;
        
        System.out.print("The value of x after swap : ");
        System.out.println(x);
        System.out.print("The value of y after swap : ");
        System.out.println(y);
        
    }
    
}
