/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hunger_status;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Hunger_status {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner hunger = new Scanner(System.in); //CREATING AN INSTANCE
        
        System.out.println("Hi what is your name?");
        String name =hunger.nextLine();
        
        System.out.println("Hi " + name+ " What is your favourite meal?");
        String favMeal = hunger.nextLine();
        
        //priming input
        String hungry = "yes"; // assume the user is hungry
        
        while ("yes".equals(hungry)){
            System.out.println("You can take another bite of "+ favMeal);
            
            System.out.println( name+ " are you still hungry?");
           String hungry2 =hungry.toLowerCase(); // convert the to lower case
           hungry2= hunger.nextLine(); //UPDATING THE PRIMING INPUT
           hungry = hungry2;
            
        }
        while(!hungry.equals("yes")&& !hungry.equals("no")){
        System.out.println("Please select yes/no");
            System.out.println("Hi " +name +"are you hungry? (yes /no)");
            hungry = hunger.nextLine() .toLowerCase();
        
    }
        System.out.println("you are full");
        hunger.close();
    }
    
    
}
