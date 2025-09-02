/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Duck;

import FlyBehavior.FlyNoWay;
import QuackBehavior.Mute;

public class DecoyDuck extends Duck {
    
    public DecoyDuck() {
        this.flyBehavior = new FlyNoWay();
        this.quackBehavior = new Mute();
    }
    @Override public void display() {
        System.out.println("I'm a Decoy Duck.");
    }
}
