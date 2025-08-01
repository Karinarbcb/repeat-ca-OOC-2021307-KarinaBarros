/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;
import interfaces.Teaching;
/**
 *
 * @author karina 2021307
 */
public class Ross extends People implements Teaching {
    public Ross (String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
        System.out.println(name + " is preparing a paleontology lecture.");
    }
    
    @Override
    public void teachTopic() {
        System.out.println(name + " teaches about dinosaurs.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " says: I'm fine! Totally fine! Absolutely fine!");
            break;
        case SAD:
            System.out.println(getName() + " says: We were on a break...");
            break;
        case EXCITED:
            System.out.println(getName() + " shouts: Pivot! Pivot! Pivot!!");
            break;
        case ANGRY:
            System.out.println(getName() + " yells: You ate my sandwich?! My Thanksgiving leftover sandwich?!");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: I'm going to the museum. Dinosaurs don’t judge me.");
            break;
    }
}
}
