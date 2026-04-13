/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp;

import java.util.Scanner;

/**
 * Main entry point for the QuickChat application.
 * Handles the console-based registration and login flow (Part 1).
 *
 * NOTE: No GUIs or JOptionPane are used — console only.
 *
 * @author Student
 * @version 1.0
 */
public class Application {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        // A single helper Login used only to call the validation methods during input
        Login validator = new Login("", "", "", "", "");

        System.out.println("=== QuickChat – Registration ===\n");

        // ── First name (no validation rules) ─────────────────────────────────
        System.out.print("Enter your first name : ");
        String firstName = scanner.nextLine();

        // ── Last name (no validation rules) ──────────────────────────────────
        System.out.print("Enter your last name  : ");
        String lastName = scanner.nextLine();

        // ── Username – keep asking until input is valid ───────────────────────
        String username = "";
        while (true) {
            System.out.print("Enter a username      : ");
            username = scanner.nextLine();

            if (validator.checkUserName(username)) {
                System.out.println("Username successfully captured.\n");
                break;
            }
            System.out.println("Username is not correctly formatted; please ensure that "
                    + "your username contains an underscore and is no more than "
                    + "five characters in length.\n");
        }
    }
}