/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;
import interfaces.Acting;

/**
 *
 * @author karina 2021307
 */
public class Joey extends People implements Acting {
    public Joey(String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
        System.out.println(name + " is rehearsing a new script.");
    }
    
    @Override
    public void performScene() {
        System.out.println(name + " performs his famous 'How you doing'?' scene.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " says: Pizza and sandwiches — best day ever!");
            break;
        case SAD:
            System.out.println(getName() + " says: I ran out of food... this is the worst day.");
            break;
        case EXCITED:
            System.out.println(getName() + " says: How you doin'? ");
            break;
        case ANGRY:
            System.out.println(getName() + " yells: JOEY DOESN'T SHARE FOOD!");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: Wanna go audition for something?");
            break;
    }
}

}
