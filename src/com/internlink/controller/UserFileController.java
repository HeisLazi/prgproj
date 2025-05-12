package com.interlink.controller;

import com.interlink.model.User;
import com.interlink.model.NamibiaRegion;
import com.interlink.service.UserDatabaseService;
import com.interlink.service.UserService;

import java.util.List;
import java.util.Scanner;

public class UserFileController {
    private static final UserService userService = new UserDatabaseService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to User Database Manager");

        while (running) {
            System.out.println("\n1. Add user  2. View users  3. Edit user  4. Exit");
            switch (scanner.nextLine()) {
                case "1": addUser();      break;
                case "2": viewUsers();    break;
                case "3": editUser();     break;
                case "4": running = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void addUser() {
        System.out.print("ID: "); Long id = Long.parseLong(scanner.nextLine());
        System.out.print("First Name: "); String fn = scanner.nextLine();
        System.out.print("Surname: ");    String sn = scanner.nextLine();
        System.out.print("Email: ");      String em = scanner.nextLine();
        System.out.print("Region: ");     NamibiaRegion rg = NamibiaRegion.valueOf(scanner.nextLine().toUpperCase());

        User u = new User();
        u.setId(id); u.setFirstName(fn); u.setSurname(sn);
        u.setEmail(em); u.setRegion(rg);
        userService.saveUser(u);
        System.out.println("User saved!");
    }

    private static void viewUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) { System.out.println("No users."); return; }
        System.out.println("ID | First | Surname | Email | Region");
        users.forEach(u ->
            System.out.printf("%d | %s | %s | %s | %s%n",
                u.getId(), u.getFirstName(), u.getSurname(), u.getEmail(), u.getRegion())
        );
    }

    private static void editUser() {
        viewUsers();
        System.out.print("Edit ID: "); Long id = Long.parseLong(scanner.nextLine());
        List<User> users = userService.getAllUsers();
        User toEdit = users.stream().filter(u->u.getId().equals(id)).findFirst().orElse(null);
        if (toEdit==null) { System.out.println("Not found."); return; }

        System.out.print("New First ("+toEdit.getFirstName()+"): ");
        String fn = scanner.nextLine(); if (!fn.isEmpty()) toEdit.setFirstName(fn);
        System.out.print("New Surname ("+toEdit.getSurname()+"): ");
        String sn = scanner.nextLine(); if (!sn.isEmpty()) toEdit.setSurname(sn);
        System.out.print("New Email ("+toEdit.getEmail()+"): ");
        String em = scanner.nextLine(); if (!em.isEmpty()) toEdit.setEmail(em);
        System.out.print("New Region ("+toEdit.getRegion()+"): ");
        String rg = scanner.nextLine(); if (!rg.isEmpty()) toEdit.setRegion(NamibiaRegion.valueOf(rg.toUpperCase()));

        userService.updateAllUsers(users);
        System.out.println("User updated!");
    }
}
