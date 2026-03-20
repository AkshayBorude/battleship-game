package com.battleship;

import com.battleship.service.BattleshipGame;

/**
 * Main class to demonstrate the Battleship Game
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     BATTLESHIP GAME SIMULATOR");
        System.out.println("========================================");
        System.out.println();

        BattleshipGame game = new BattleshipGame();

        // Initialize game with 10x10 battlefield
        game.initGame(10);
        game.addShip("SH1", 2, 1, 1, 6, 1);   // Small ship top-left
        game.addShip("SH2", 2, 3, 5, 8, 5);   // Small ship middle
        game.addShip("SH3", 2, 1, 8, 6, 8);   // Small ship bottom-left

        // View battlefield before game starts
        System.out.println("Initial Battlefield Setup:");
        game.viewBattleField();

        // Start the game (will run until completion)
        game.startGame();

        // View final battlefield
        System.out.println("\nFinal Battlefield:");
        game.viewBattleField();
    }
}
