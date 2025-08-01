/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package items;

/**
 *
 * @author karina 2021307
 */
public class Guitar extends Item {
    public Guitar(String name) {
        super(name);
    }

    @Override
    public void use() {
        System.out.println("Someone plays the " + name + ".");
    }
}