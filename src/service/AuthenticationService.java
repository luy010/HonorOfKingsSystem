package service;

import model.*;

public class AuthenticationService {
    private GameDataManager dataManager;

    public AuthenticationService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public Person login(String username, String password) {
        Admin admin = dataManager.getAdmins().get(username);
        if (admin != null && admin.login(password)) {
            dataManager.setCurrentAdmin(admin);
            return admin;
        }
        Player player = dataManager.getPlayers().get(username);
        if (player != null && player.login(password)) {
            dataManager.setCurrentPlayer(player);
            return player;
        }
        return null;
    }

    public void logout() {
        dataManager.setCurrentAdmin(null);
        dataManager.setCurrentPlayer(null);
    }

    public Person getCurrentUser() {
        if (dataManager.getCurrentAdmin() != null) return dataManager.getCurrentAdmin();
        return dataManager.getCurrentPlayer();
    }
}