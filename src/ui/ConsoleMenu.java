package ui;

import service.*;
import model.*;
import java.util.*;

public class ConsoleMenu {
    private AuthenticationService authService;
    private SearchService searchService;
    private RankingService rankingService;
    private Scanner scanner;

    public ConsoleMenu(AuthenticationService auth, SearchService search, RankingService ranking) {
        this.authService = auth;
        this.searchService = search;
        this.rankingService = ranking;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            Person user = authService.getCurrentUser();
            if (user == null) {
                showLoginMenu();
            } else if (user instanceof Admin) {
                showAdminMenu();
            } else if (user instanceof Player) {
                showPlayerMenu((Player) user);
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n1. 登录\n2. 退出");
        System.out.print("请选择: ");
        int choice = Integer.parseInt(scanner.nextLine());
        if (choice == 1) {
            System.out.print("用户名: ");
            String username = scanner.nextLine();
            System.out.print("密码: ");
            String password = scanner.nextLine();
            Person user = authService.login(username, password);
            if (user != null) {
                System.out.println("欢迎, " + user.getName());
            } else {
                System.out.println("用户名或密码错误");
            }
        } else if (choice == 2) {
            System.exit(0);
        }
    }

    private void showAdminMenu() {
        System.out.println("\n--- 管理员菜单 ---");
        System.out.println("1. 查找玩家");
        System.out.println("2. 队伍概览");
        System.out.println("3. 英雄详情");
        System.out.println("4. 装备统计");
        System.out.println("5. 比赛历史");
        System.out.println("6. 排行榜");
        System.out.println("7. 数据管理（预留）");
        System.out.println("8. 登出");
        System.out.print("请选择: ");
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> playerLookup();
            case 2 -> teamOverview();
            case 3 -> heroDetails();
            case 4 -> equipmentStats();
            case 5 -> matchHistory();
            case 6 -> showLeaderboard();
            case 7 -> System.out.println("数据管理功能尚未实现");
            case 8 -> authService.logout();
            default -> System.out.println("无效输入");
        }
    }

    private void showPlayerMenu(Player player) {
        System.out.println("\n--- 玩家菜单 ---");
        System.out.println("1. 查看我的信息");
        System.out.println("2. 查找玩家");
        System.out.println("3. 队伍概览");
        System.out.println("4. 英雄详情");
        System.out.println("5. 装备统计");
        System.out.println("6. 比赛历史");
        System.out.println("7. 排行榜");
        System.out.println("8. 登出");
        System.out.print("请选择: ");
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> viewMyInfo(player);
            case 2 -> playerLookup();
            case 3 -> teamOverview();
            case 4 -> heroDetails();
            case 5 -> equipmentStats();
            case 6 -> matchHistory();
            case 7 -> showLeaderboard();
            case 8 -> authService.logout();
            default -> System.out.println("无效输入");
        }
    }

    // ----- 以下为各功能的实现（调用服务层，并负责输出）-----

    private void playerLookup() {
        System.out.print("输入玩家姓名: ");
        String name = scanner.nextLine();
        Player p = searchService.findPlayerByName(name);
        if (p == null) {
            System.out.println("未找到该玩家");
            return;
        }
        System.out.println("ID: " + p.getId() + ", 姓名: " + p.getName() + ", 等级: " + p.getLevel() + ", 胜率: " + p.getWinRate());
        System.out.println("拥有的英雄:");
        for (Hero h : p.getOwnedHeroes()) {
            System.out.println("  " + h.getHeroName() + " (" + h.getType().getDisplayName() + ")");
        }
    }

    private void teamOverview() {
        System.out.print("输入队伍ID: ");
        String id = scanner.nextLine();
        Team t = searchService.findTeamByIdOrName(id);
        if (t == null) {
            System.out.println("未找到该队伍");
            return;
        }
        System.out.println("队伍ID: " + t.getTeamId() + ", 总比赛数: " + t.getTotalMatches() + ", 胜率: " + t.getWinRate());
        System.out.println("成员:");
        for (Player p : t.getMembers()) {
            System.out.println("  " + p.getName() + " (等级 " + p.getLevel() + ")");
        }
    }

    private void heroDetails() {
        System.out.print("输入英雄名称: ");
        String name = scanner.nextLine();
        Hero h = searchService.findHeroByName(name);
        if (h == null) {
            System.out.println("未找到该英雄");
            return;
        }
        System.out.println("英雄: " + h.getHeroName() + ", 类型: " + h.getType().getDisplayName() + ", 基础攻击力: " + h.getBaseATK());
        System.out.println("可适配装备:");
        for (Equipment e : h.getCompatibleEquipment()) {
            System.out.println("  " + e.getEquipName());
        }
    }

    private void equipmentStats() {
        var list = rankingService.getEquipmentRankByUsage();
        System.out.println("装备使用次数排名:");
        for (Equipment e : list) {
            System.out.println(e.getEquipName() + " - 使用次数: " + e.getUsageCount());
        }
    }

    private void matchHistory() {
        System.out.print("输入玩家姓名: ");
        String name = scanner.nextLine();
        Player p = searchService.findPlayerByName(name);
        if (p == null) {
            System.out.println("未找到该玩家");
            return;
        }
        var matches = searchService.getMatchHistory(p, 5);
        if (matches.isEmpty()) {
            System.out.println("没有比赛记录");
        } else {
            for (MatchRecord m : matches) {
                System.out.println("比赛 " + m.getMatchId() + " 日期: " + m.getDate() + " 结果: " + m.getResult());
            }
        }
    }

    private void showLeaderboard() {
        var top = rankingService.getLeaderboardByWinRate(10);
        System.out.println("胜率排行前十:");
        int i = 1;
        for (Player p : top) {
            System.out.println((i++) + ". " + p.getName() + " - 胜率: " + p.getWinRate());
        }
    }

    private void viewMyInfo(Player player) {
        System.out.println("ID: " + player.getId() + ", 姓名: " + player.getName() + ", 等级: " + player.getLevel() + ", 胜率: " + player.getWinRate());
        System.out.println("拥有的英雄:");
        for (Hero h : player.getOwnedHeroes()) {
            System.out.println("  " + h.getHeroName());
        }
    }
}