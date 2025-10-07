package com.pluralsight;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
     do {
         try{
             String[] quotes = new String [10];

             quotes[0] = "You either die a hero or live long enough to see yourself become the villain";
             quotes[1] = "Fear is a tool. When that light hits the sky, it's not just a call. It's a warning";
             quotes[2] = "It's not who I am underneath, but what I do, that defines me";
             quotes[3] = "I won't kill you, but I don't have to save you";
             quotes[4] = "Sometimes the truth isn't good enough, sometimes people deserve more. Sometimes people deserve to have their faith rewarded";
             quotes[5] = "I am vengeance! I am the night! I am Batman!";
             quotes[6] = "You don't fear death. You think this makes you strong. It makes you weak";
             quotes[7] = "With great power comes great responsibility";
             quotes[8] = "Friendly neighborhood Spider-Man";
             quotes[9] = "Everyone keeps telling me how my story is supposed to go. Nah, I'mma do my own thing";


             System.out.println("please enter a quote to display 1-10");



             int number = scanner.nextInt();
             scanner.nextLine();

             System.out.println(quotes[number -1]);
         } catch (Exception e){
             System.out.println("Invalid Input");
         }
         System.out.println("would you like to see another? (Y/N)");

     } while (scanner.nextLine().equalsIgnoreCase("Y"));







    }
}