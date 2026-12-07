package web;

import application.PlayerService;
import application.QuestService;
import application.ReportService;
import infrastructure.PlayerMemoryRepository;
import infrastructure.QuestMemoryRepository;

import java.util.Scanner;

public class GameConsole {

    public static void main(String[] args) {

        Scanner scanner = new Scanner( System.in );

        PlayerService playerService = new PlayerService( new PlayerMemoryRepository() );

        QuestService questService = new QuestService( new QuestMemoryRepository() );

        ReportService reportService = new ReportService();

        MenuController menuController = new MenuController( playerService, questService, reportService );

        boolean running = true;
        while (running) {

            displayMenu();

            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 7) {
                running = false;
            } else {
                menuController.handleOption( option, scanner );
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=========================");
        System.out.println("RPG QUEST MANAGEMENT");
        System.out.println("=========================");
        System.out.println("1. Create Player");
        System.out.println("2. Create Basic Quest");
        System.out.println("3. Create Epic Quest");
        System.out.println("4. Accept Quest");
        System.out.println("5. Complete Quest");
        System.out.println("6. View Player Report");
        System.out.println("7. Exit");
        System.out.print("Select option: ");
    }
}