/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package people;

import enums.Mood;

/**
 *
 * @author karina 2021307
 */
public abstract class People {
    protected String name;
    protected int age;
    protected Mood mood;    
    
    public People(String name, int age, Mood mood) {
        this.name = name;
        this.age = age;
        this.mood = mood;
    }
    
    public abstract void doDailyTask();
    
    public void speak() {
        System.out.println(name + " says: How you doin'?");
    }
    
    public String getName(){
    return name;
    }
    
    public Mood getMood(){
        return mood;
    }
    
}
