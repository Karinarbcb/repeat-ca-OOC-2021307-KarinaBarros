/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package items;

/**
 *
 * @author karin
 */
public class Notebook extends Item {
    public Notebook(String name) {
        super(name);
    }

    @Override
    public void use() {
        System.out.println(name + " is being use to write notes.");
    }
}