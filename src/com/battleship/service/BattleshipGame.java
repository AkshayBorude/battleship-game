package com.battleship.service;

/**
 * Battleship Game API - Facade for game operations
 * This class provides a simple interface to the game engine
 * Follows Facade Pattern and Dependency Inversion Principle
 */
public class BattleshipGame {
    private final GameEngine gameEngine;

    public BattleshipGame() {
        this.gameEngine = new GameEngine();
    }

    /**
     * Initialize the game with a battlefield of size NxN
     * The left half N/2xN will be assigned to PlayerA
     * The right half will be assigned to PlayerB
     * 
     * @param n Size of the battlefield (must be even and positive)
     */
    public void initGame(int n) {
        gameEngine.initGame(n);
    }

    /**
     * Add a ship of given size at the given coordinates in both players' fleet
     * Ships are square-shaped with the given center coordinate
     * 
     * @param id Unique identifier for the ship
     * @param size Size of the ship (must be even)
     * @param xPositionPlayerA X coordinate of ship center for PlayerA
     * @param yPositionPlayerA Y coordinate of ship center for PlayerA
     * @param xPositionPlayerB X coordinate of ship center for PlayerB
     * @param yPositionPlayerB Y coordinate of ship center for PlayerB
     */
    public void addShip(String id, int size, int xPositionPlayerA, int yPositionPlayerA, 
                       int xPositionPlayerB, int yPositionPlayerB) {
        gameEngine.addShip(id, size, xPositionPlayerA, yPositionPlayerA, 
                          xPositionPlayerB, yPositionPlayerB);
    }

    /**
     * Start the game
     * PlayerA will always take the first turn
     * The game will run until one player wins
     */
    public void startGame() {
        gameEngine.startGame();
    }

    /**
     * Display the battlefield as a NxN grid with all ships
     * PlayerA's ships are marked as A-{ship_id}
     * PlayerB's ships are marked as B-{ship_id}
     */
    public void viewBattleField() {
        gameEngine.viewBattleField();
    }

    /**
     * Get the game engine (for advanced usage/testing)
     */
    public GameEngine getGameEngine() {
        return gameEngine;
    }
}
