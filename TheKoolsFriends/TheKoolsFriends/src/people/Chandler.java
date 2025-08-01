/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import interfaces.WorkingRemotely;
import enums.Mood;

/**
 *
 * @author karina 2021307
 */
public class Chandler extends People implements WorkingRemotely {
    public Chandler(String name, int age, Mood mood) {
        super(name, age, mood);
    }
    
    @Override
    public void doDailyTask() {
        System.out.println(getName() + " is writing marketing emails.");
    }
    
    @Override
    public void joinZoomCall() {
        System.out.println(name + " jpoins a boring Zoom call.");
    }
    @Override
public void speak() {
    switch (getMood()) {
        case HAPPY:
            System.out.println(getName() + " jokes: Could I BE any happier?");
            break;
        case SAD:
            System.out.println(getName() + " says: I'm not great at the advice... Can I interest you in a sarcastic comment?");
            break;
        case EXCITED:
            System.out.println(getName() + " says: I made a joke and Monica actually laughed! It’s a win!");
            break;
        case ANGRY:
            System.out.println(getName() + " yells: I’m not great at being serious, but I'm seriously mad now!");
            break;
        case NEUTRAL:
            System.out.println(getName() + " says: I'm not so good with the whole... feelings thing.");
            break;
    }
}   
}
