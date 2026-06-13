import service.*;
import ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        GameDataManager dataManager = GameDataManager.getInstance();
        dataManager.initData();

        // Add shutdown hook to save data before exit
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nSaving data before exit...");
            dataManager.saveData();
        }));

        AuthenticationService authService = new AuthenticationService(dataManager);
        SearchService searchService = new SearchService(dataManager);
        RankingService rankingService = new RankingService(dataManager);

        ConsoleMenu menu = new ConsoleMenu(authService, searchService, rankingService);
        menu.start();
    }
}