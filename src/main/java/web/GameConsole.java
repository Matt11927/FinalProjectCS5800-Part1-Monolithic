package web;

import application.PlayerService;
import application.QuestService;
import application.ReportService;
import domain.model.Player;
import infrastructure.InMemoryPlayerRepository;
import infrastructure.InMemoryQuestRepository;

import java.util.Scanner;

public class GameConsole {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PlayerService playerService =
                new PlayerService(
                        new InMemoryPlayerRepository()
                );

        QuestService questService =
                new QuestService(
                        new InMemoryQuestRepository()
                );

        ReportService reportService =
                new ReportService();

        boolean running = true;

        while (running) {

            System.out.println("\n=========================");
            System.out.println("RPG QUEST MANAGEMENT");
            System.out.println("=========================");
            System.out.println("1. Create Player");
            System.out.println("2. Create Basic Quest");
            System.out.println("3. Accept Quest");
            System.out.println("4. Complete Quest");
            System.out.println("5. View Player");
            System.out.println("6. Exit");
            System.out.print("Select option: ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:

                    System.out.print(
                            "Player Name: "
                    );

                    String playerName =
                            scanner.nextLine();

                    playerService.createPlayer(
                            playerName
                    );

                    System.out.println(
                            "Player created."
                    );

                    break;

                case 2:

                    System.out.print(
                            "Quest Name: "
                    );

                    String questName =
                            scanner.nextLine();

                    System.out.print(
                            "Description: "
                    );

                    String description =
                            scanner.nextLine();

                    questService.createBasicQuest(
                            questName,
                            description
                    );

                    System.out.println(
                            "Quest created."
                    );

                    break;

                case 3:

                    System.out.print(
                            "Quest Name: "
                    );

                    questName =
                            scanner.nextLine();

                    questService.acceptQuest(
                            questName
                    );

                    System.out.println(
                            "Quest accepted."
                    );

                    break;

                case 4:

                    System.out.print(
                            "Quest Name: "
                    );

                    questName =
                            scanner.nextLine();

                    questService.completeQuest(
                            questName
                    );

                    System.out.println(
                            "Quest completed."
                    );

                    break;

                case 5:

                    System.out.print(
                            "Player Name: "
                    );

                    playerName =
                            scanner.nextLine();

                    Player player =
                            playerService.getPlayer(
                                    playerName
                            );

                    System.out.println(
                            reportService
                                    .generatePlayerReport(
                                            player
                                    )
                    );

                    break;

                case 6:

                    running = false;
                    break;

                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }

        scanner.close();
    }
}