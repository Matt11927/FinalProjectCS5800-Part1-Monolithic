package web;

import application.*;
import domain.model.*;
import infrastructure.QuestMemoryRepository;

import java.util.Scanner;

public class MenuController {

    private final PlayerService playerService;
    private final QuestService questService;
    private final ReportService reportService;

    public MenuController( PlayerService playerService, QuestService questService, ReportService reportService ) {
        this.playerService = playerService;
        this.questService = questService;
        this.reportService = reportService;
    }

    public void handleOption( int option, Scanner scanner ) {
        switch (option) {
            case 1:
                System.out.print( "Enter Player Name: " );
                String playerName = scanner.nextLine();
                playerService.createPlayer(playerName);

                GameManager.getInstance().setCurrentPlayer( playerService.getPlayer( playerName ) );

                System.out.println( "Your Player has been created." );
                break;

            case 2:
                System.out.print( "Enter Quest Name: " );
                String questName = scanner.nextLine();

                System.out.print( "Enter Quest Details: " );
                String questDetails = scanner.nextLine();

                questService.createBasicQuest( questName, questDetails );

                System.out.println( "Basic quest has been created." );
                break;

            case 3:
                System.out.print( "Enter Quest Name: " );
                questName = scanner.nextLine();

                System.out.print( "Enter Quest Details: " );
                questDetails = scanner.nextLine();

                questService.createEpicQuest( questName, questDetails );

                System.out.println( "Epic quest has been created." );
                break;

            case 4:
                try{
                System.out.println( "\n Available Quests: ");
                for( Quest quest : questService.getAllQuests()){
                    System.out.println( "- " + quest.getQuestName() );
                }

                System.out.print( "Enter Quest Name: " );
                questName = scanner.nextLine();

                questService.acceptQuest( questName );

                System.out.println( "Quest accepted." );
                } catch (IllegalArgumentException e){
                    System.out.println( "Quest Not Found" );
                }
                break;

            case 5:
                try {
                    System.out.print("Enter Quest Name: ");
                    questName = scanner.nextLine();

                    questService.completeQuest(questName);

                    System.out.println("Quest completed.");
                } catch (IllegalArgumentException e){
                    System.out.println( "Quest Not Found" );
                }catch (IllegalStateException e) {
                    System.out.println( e.getMessage() );
                }
                break;

            case 6:
                System.out.print( "Enter Player Name: " );
                playerName = scanner.nextLine();

                Player player = playerService.getPlayer( playerName );

                if( player == null ){
                    System.out.println( "Player Not Found" );
                }else {
                    System.out.println(reportService.generatePlayerReport(player));
                }
                break;

            default:
                System.out.println( "Invalid option." );
        }
    }
}