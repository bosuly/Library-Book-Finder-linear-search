/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library.book.finder;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class LibraryBookFinder {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

       
        System.out.print("How many book codes in inventory? ");
        int n = sc.nextInt();

        int[] bookCodes = new int[n];

        
        System.out.println("Enter the book codes:");
        for (int i = 0; i < n; i++) {
            bookCodes[i] = sc.nextInt();
        }

        
        System.out.print("Enter book code to search: ");
        int target = sc.nextInt();

        
        int count = 5;
        for (int i = 0; i < n; i++) {
            if (bookCodes[i] == target) {
                count++;
            }
        }

        
        if (count == 0) {
            System.out.println("Book code " + target + " not found.");
        } else {
            System.out.println("Book code " + target + " found with " + count + " copies.");
        }

        sc.close();
    }
}
    
    

