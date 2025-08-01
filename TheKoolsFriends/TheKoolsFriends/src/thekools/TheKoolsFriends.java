/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thekools;

import people.*;
import items.*;
import enums.Mood;
import java.util.*;
import interfaces.*;

/**
 *
 * @author karina 2021307
 */
public class TheKoolsFriends {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Creating list of characters w/ their mood
        List<People> characters = new ArrayList<>();
        characters.add(new Monica("Monica", 30, Mood.HAPPY));
        characters.add(new Joey("Joey", 31, Mood.EXCITED));
        characters.add(new Phoebe("Phoebe", 32, Mood.NEUTRAL));
        characters.add(new Rachel("Rachel", 29, Mood.SAD));
        characters.add(new Ross("Ross", 34, Mood.SAD));
        characters.add(new Chandler("Chandler", 33, Mood.ANGRY));
        
        //Creating list of items
        List<Item> items = new ArrayList<>();
        items.add(new Coffee("Capuccino"));
        items.add(new Guitar("Guitar"));
        items.add(new Script("Season 3 Script Days of our lives."));
        items.add(new Notebook("Rachel's Diary"));
        
        boolean playing = true;
        
        System.out.println("Welcome to The Kools: FRIENDS Edition!");
                        
        while(playing) {
            try{
            System.out.println("\n========= MENU =========");  //Creation of menu option
            System.out.println("1- List all characters");
            System.out.println("2- Interact with a character");
            System.out.println("3- Use an item");
            System.out.println("4- Check a character's mood");
            System.out.println("5- Perform character's special action");
            System.out.println("0- Exit game");
            System.out.println("Choose and option: ");
            
            int option = scanner.nextInt();
            scanner.nextLine();
            
            switch (option) { //Suggestions for each option
                case 1:
                    System.out.println("\n Characters:");
                    for (int i = 0; i < characters.size(); i++) {
                        System.out.println((i + 1) + " - " + characters.get(i).getName());
                    }
                    break;
                    
                case 2: //Add mood. Use override method from subclasses and show
                    System.out.println("Choose a characters to interact with: ");
                    for (int i = 0; i < characters.size(); i++) { //Show the numbers from the characters.
                        System.out.println((i + 1) + " - " + characters.get(i).getName()); 
                                }
                    
                    System.out.println("Enter characters number: ");
                    int choice = scanner.nextInt();
                    int index = choice - 1;
                    
                    if(index >= 0 && index < characters.size()) {
                        People p = characters.get(index);
                        p.speak();
                        p.doDailyTask();
                    } else {
                        System.out.println("Invalid character number");
                    }
                    break;
                 
                case 3: 
                    System.out.println("\n Items:");
                    for (int i = 0; i < items.size(); i++) {
                        System.out.println((i + 1) + " - " + items.get(i).getName());
                    }
                    System.out.println("Choose item to use: ");
                    int itemChoice = scanner.nextInt();
                    scanner.nextLine();
                    int itemIndex = itemChoice - 1;
                    if (itemIndex >= 0 && itemIndex < items.size()) {
                        items.get(itemIndex).use();
                    } else {
                        System.out.println("Invalid item number.");
                    }
                    break;
                    
                case 4: 
                    System.out.println("\nWhose mood would you like to check?");
                    for (int i = 0; i < characters.size(); i++) {
                        System.out.println((i + 1) + " - " + characters.get(i).getName());
                    }
                    
                    System.out.println("Enter character number: ");
                    int moodChoice = scanner.nextInt();
                    scanner.nextLine();
                    
                    int moodIndex = moodChoice - 1;
                    if (moodIndex >= 0 && moodIndex < characters.size()) {
                        People selected = characters.get(moodIndex);
                        System.out.println(selected.getName() + " got a wierd mesage and is feeling quite " +
                                selected.getMood());  
                    } else {
                        System.out.println("Invalid choice.");
                    }
                    break;
                    
                case 5:
                    System.out.println("Character with possible special action: "); //Interfaces interactions
                    for (int i = 0; i < characters.size(); i++) {
                        System.out.println((i + 1) + " - " + characters.get(i).getName());
                    }
                    
                    int specialChoice = scanner.nextInt();
                    scanner.nextLine();
                    int specialIndex = specialChoice - 1;
                    if (specialIndex >= 0 && specialIndex < characters.size()) {
                        People p = characters.get(specialIndex);
                        
                        boolean didSomething = false;
                        
                        if (p instanceof Singing) {
                            ((Singing) p).singSong();
                        }
                        if(p instanceof Styling) {
                            ((Styling) p).dressUp();
                             didSomething = true;
                        }
                        if (p instanceof WorkingRemotely) {
                            ((WorkingRemotely) p).joinZoomCall();
                            didSomething = true;
                        }
                        if (p instanceof Cooking) {
                            ((Cooking) p).cook();
                            didSomething = true;
                        }
                        if (p instanceof Acting) {
                            ((Acting) p).performScene();
                            didSomething = true;
                        }
                        if (p instanceof Teaching) {
                            ((Teaching) p).teachTopic();
                            didSomething = true;
                        }
                        if (!didSomething) {
                            System.out.println(p.getName() + " has no special action.");
                        }
                    } else {
                        System.out.println("Invalid character number.");
                    }
                    break;
                    
                case 0: //Exit loop
                    playing = false;
                    System.out.println("Exiting the game. Bye!");
                    break;
                    
                default: 
                    System.out.println("Invalid option. Try again.");
            }
            }catch (InputMismatchException e) { //Handle cases where is use a non-integer value
                System.out.println("Please, enter a valid number.");
                scanner.nextLine();
            }catch (Exception e) { //Generic error mesage
                System.out.println("Unexpected error: " + e.getMessage());
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
}