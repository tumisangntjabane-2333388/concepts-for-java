/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package compare2;
import java.util.Scanner;
/**
 *
 * @author Ntja
 */
public class Compare2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter first value");
        double x = scanner.nextDouble();
        
        System.out.println("Enter second value");
        double y = scanner.nextDouble();
        
        System.out.println("Enter third value");
        double z = scanner.nextDouble();
        
        double large;
        
        if(x >= y && x >= z)
        {
        
            large = x;
        } else if (y >= x && y >= z) {
        
            large = y;
        }
        else{
        
            large = z;
        }
        
        scanner.close();
    }
    
}
