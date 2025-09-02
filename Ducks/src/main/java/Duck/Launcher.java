/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// Duck/TestDrive.java
package Duck;


import FlyBehavior.FlyRocketPowered;
import QuackBehavior.Quack;

public class Launcher {
    public static void main(String[] args) {
        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();
        

        System.out.println("------");

        Duck rubber = new RubberDuck();
        rubber.display();
        rubber.performQuack();
        rubber.performFly();
        

        System.out.println("------");

        Duck decoy = new DecoyDuck();
        decoy.display();
        decoy.performQuack();
        decoy.performFly();
        
        System.out.println("\n--- Cambiando comportamiento dinámicamente ---");
        
        decoy.flyBehavior  = new FlyRocketPowered(); 
        decoy.quackBehavior = new Quack();           

        decoy.performFly();     
        decoy.performQuack();      

        decoy.performFly();   
        decoy.performQuack(); 
    }
}
