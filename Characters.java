/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package characters;
import java.util.Scanner;
/**
 *
 * @author Ntja
 */
public class Characters {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a character: ");
        char input = scanner.next().charAt(0);
        
        int value = (int) input;
        
        System.out.println("character value: " + input);
        System.out.println("ASCII value:" + value);
        
        scanner.close();
    }
    
}
