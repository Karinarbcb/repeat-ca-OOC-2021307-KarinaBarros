/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package items;

/**
 *
 * @author karina 2021307
 */
public class Coffee extends Item {
    public Coffee(String name) {
        super(name);
    }

    @Override
    public void use() {
        System.out.println("Drinking a cup of " + name + " at Central Perk.");
    }
}

