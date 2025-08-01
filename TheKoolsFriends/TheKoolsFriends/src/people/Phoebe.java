/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;
import interfaces.Singing;
/**
 *
 * @author karina 2021307
 */
public class Phoebe extends People implements Singing {
    public Phoebe(String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
            System.out.println(getName() + " is writing a new song.");
    }
    
    @Override
    public void singSong() {
        System.out.println(name + " sings 'Smelly Cat'.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " sings: Smelly cat, smelly cat, what are they feeding you? 🎶");
            break;
        case SAD:
            System.out.println(getName() + " says: My cab got stolen again... by my twin.");
            break;
        case EXCITED:
            System.out.println(getName() + " shouts: Let's go sing at Central Perk RIGHT NOW!");
            break;
        case ANGRY:
            System.out.println(getName() + " says: I'm going to unleash Regina Phalange if this keeps up.");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: I had a vision, but I forgot what it was.");
            break;
    }
}
}
