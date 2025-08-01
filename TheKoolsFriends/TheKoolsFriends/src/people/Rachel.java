/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;
import interfaces.Styling;

/**
 *
 * @author karina 2021307
 */
public class Rachel extends People implements Styling {
    public Rachel(String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
        System.out.println(name + " is helping a customer at the fashion store.");
    }
    
    @Override
    public void dressUp() {
        System.out.println(name + " styles a new outfit for the day.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " says: Look at me! I'm a waitress... with style!");
            break;
        case SAD:
            System.out.println(getName() + " says: I can't believe Ross made that pros and cons list...");
            break;
        case EXCITED:
            System.out.println(getName() + " says: OMG! I got the job at Ralph Lauren!");
            break;
        case ANGRY:
            System.out.println(getName() + " yells: It’s NOT that common, it DOESN’T happen to every guy, and it IS a big deal!");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: I'm not just a pretty face... but I'm still figuring things out.");
            break;
    }
}
}