/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;
import interfaces.Cooking;

/**
 *
 * @author karina 2021307
 */
public class Monica extends People implements Cooking { //add import
    public Monica(String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
        System.out.println(name + " is cooking something fancy.");
    }
    
    @Override
    public void cook() {
        System.out.println(name + " bakes a perfect lasagna.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " says: I cleaned the whole apartment and I feel AMAZING!");
            break;
        case SAD:
            System.out.println(getName() + " says: Nobody appreciates how clean I keep everything...");
            break;
        case EXCITED:
            System.out.println(getName() + " says: Let's cook! Who wants lasagna?");
            break;
        case ANGRY:
            System.out.println(getName() + " yells: IF YOU TOUCH MY TOWELS ONE MORE TIME!");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: I guess I’ll just re-label the spice rack again.");
            break;
    }
}
}

