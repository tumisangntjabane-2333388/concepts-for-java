/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package comparenums;
import java.util.Scanner;
/**
 *
 * @author Ntja
 */
public class CompareNums {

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
        large = Math.max(x, Math.max(y, z));
        System.out.println("large value:" + large);
        
        scanner.close();
    }
    
}
