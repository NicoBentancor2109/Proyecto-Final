package com.VideoGame;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VideoGameList gameList = new VideoGameList();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("1. List Games");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1:
                    gameList.displayGames();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (option != 0);

        scanner.close();
    }
}