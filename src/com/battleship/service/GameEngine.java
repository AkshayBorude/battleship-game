package com.battleship.service;

import com.battleship.exception.InvalidGameOperationException;
import com.battleship.exception.InvalidShipPlacementException;
import com.battleship.model.*;
import com.battleship.strategy.FireStrategy;
import com.battleship.strategy.RandomFireStrategy;
import com.battleship.util.ShipValidator;

/**
 * Game Engine - manages the core game logic
 * Single Responsibility: Manages game state and turn execution
 */
public class GameEngine {
    private Battlefield battlefield;
    private Player playerA;
    private Player playerB;
    private Player currentPlayer;
    private Player opponent;
    private boolean gameStarted;
    private boolean gameEnded;
    private final FireStrategy fireStrategy;

    public GameEngine() {
        this.fireStrategy = new RandomFireStrategy();
        this.gameStarted = false;
        this.gameEnded = false;
    }

    /**
     * Initialize the game with battlefield size
     */
    public void initGame(int n) {
        if (n <= 0) {
            throw new InvalidGameOperationException("Battlefield size must be positive");
        }

        if (n % 2 != 0) {
            throw new InvalidGameOperationException(
                "Battlefield size must be even to divide equally between players"
            );
        }

        this.battlefield = new Battlefield(n);
        
        // Player A gets left half: X[0, n/2-1], Y[0, n-1]
        this.playerA = new Player("PlayerA", 0, n / 2 - 1, 0, n - 1);
        
        // Player B gets right half: X[n/2, n-1], Y[0, n-1]
        this.playerB = new Player("PlayerB", n / 2, n - 1, 0, n - 1);
        
        this.currentPlayer = playerA;
        this.opponent = playerB;
        this.gameStarted = false;
        this.gameEnded = false;

        System.out.println("Game initialized with battlefield size: " + n + "x" + n);
        System.out.println("PlayerA territory: X[0-" + (n/2-1) + "], Y[0-" + (n-1) + "]");
        System.out.println("PlayerB territory: X[" + (n/2) + "-" + (n-1) + "], Y[0-" + (n-1) + "]");
        System.out.println();
    }

    /**
     * Add a ship to both players' fleets
     */
    public void addShip(String id, int size, int xPosPlayerA, int yPosPlayerA, 
                       int xPosPlayerB, int yPosPlayerB) {
        if (battlefield == null) {
            throw new InvalidGameOperationException("Game must be initialized before adding ships");
        }

        if (gameStarted) {
            throw new InvalidGameOperationException("Cannot add ships after game has started");
        }

        // Validate and create ships
        int n = battlefield.getSize();
        ShipValidator.validateShipProperties(id, size, xPosPlayerA, yPosPlayerA, n);
        ShipValidator.validateShipProperties(id, size, xPosPlayerB, yPosPlayerB, n);

        Ship shipA = new Ship(id, size, new Point(xPosPlayerA, yPosPlayerA));
        Ship shipB = new Ship(id, size, new Point(xPosPlayerB, yPosPlayerB));

        // Validate placement
        ShipValidator.validateShipPlacement(shipA, playerA);
        ShipValidator.validateShipPlacement(shipB, playerB);

        // Add ships to players
        playerA.addShip(shipA);
        playerB.addShip(shipB);

        System.out.println("Ship '" + id + "' added successfully:");
        System.out.println("  PlayerA: Center=" + shipA.getCenter() + ", Size=" + size);
        System.out.println("  PlayerB: Center=" + shipB.getCenter() + ", Size=" + size);
        System.out.println();
    }

    /**
     * Start the game
     */
    public void startGame() {
        if (battlefield == null) {
            throw new InvalidGameOperationException("Game must be initialized before starting");
        }

        if (playerA.getFleet().isEmpty() || playerB.getFleet().isEmpty()) {
            throw new InvalidGameOperationException("Both players must have ships before starting");
        }

        if (playerA.getFleet().size() != playerB.getFleet().size()) {
            throw new InvalidGameOperationException("Both players must have equal number of ships");
        }

        gameStarted = true;
        System.out.println("=".repeat(60));
        System.out.println("GAME STARTED!");
        System.out.println("PlayerA has " + playerA.getFleet().size() + " ships");
        System.out.println("PlayerB has " + playerB.getFleet().size() + " ships");
        System.out.println("=".repeat(60));
        System.out.println();

        // Play game until someone wins
        playGame();
    }

    /**
     * Main game loop
     */
    private void playGame() {
        int turnNumber = 1;

        while (!gameEnded) {
            System.out.println("--- Turn " + turnNumber + " ---");
            executeTurn();
            
            // Check if game ended
            if (opponent.hasLost()) {
                endGame();
            } else {
                switchTurns();
            }
            
            turnNumber++;
            System.out.println();
        }
    }

    /**
     * Execute a single turn
     */
    private void executeTurn() {
        // Generate target using strategy
        Point target = fireStrategy.generateTarget(
            opponent, 
            battlefield.getFiredCoordinates(), 
            battlefield.getSize()
        );

        // Record the fire
        battlefield.recordFire(target);

        System.out.print(currentPlayer.getName()
                + "'s turn: Missile fired at " + target + ". ");

        // Check if hit
        Ship hitShip = opponent.getShipAt(target);
        
        if (hitShip != null) {
            System.out.println("\"Hit\".");
            hitShip.destroy();
            battlefield.markHit(target);
            System.out.println(opponent.getName() + "'s ship with id \"" + 
                             hitShip.getId() + "\" destroyed.");
        } else {
            System.out.println("\"Miss\".");
            battlefield.markMiss(target);
        }
    }

    /**
     * Switch turns between players
     */
    private void switchTurns() {
        Player temp = currentPlayer;
        currentPlayer = opponent;
        opponent = temp;
    }

    /**
     * End the game and announce winner
     */
    private void endGame() {
        gameEnded = true;
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("GAME OVER!");
        System.out.println(currentPlayer.getName()
                + " wins! All of " +
                opponent.getName() + "'s ships have been destroyed.");
        System.out.println("=".repeat(60));
    }

    /**
     * View the battlefield
     */
    public void viewBattleField() {
        if (battlefield == null) {
            throw new InvalidGameOperationException("Game must be initialized first");
        }
        System.out.println("\n=== BATTLEFIELD VIEW ===\n");
        // Create a temporary battlefield for display
        Battlefield displayField = new Battlefield(battlefield.getSize());
        // Place all ships
        for (Ship ship : playerA.getFleet()) {
            String marker = ship.isDestroyed() ? "X" : "A-" + ship.getId();
            displayField.placeShip(marker, ship.getOccupiedGrids());
        }
        for (Ship ship : playerB.getFleet()) {
            String marker = ship.isDestroyed() ? "X" : "B-" + ship.getId();
            displayField.placeShip(marker, ship.getOccupiedGrids());
        }
        // Mark misses
        for (Point point : battlefield.getFiredCoordinates()) {
            if (playerA.getShipAt(point) == null && playerB.getShipAt(point) == null) {
                displayField.markMiss(point);
            }
        }
        
        System.out.println(displayField.display());
        System.out.println("Legend:");
        System.out.println("  ~ = Water");
        System.out.println("  A-XX = PlayerA's ship");
        System.out.println("  B-XX = PlayerB's ship");
        System.out.println("  X = Destroyed ship / Hit");
        System.out.println("  O = Miss");
        System.out.println();
    }

    // Getters for testing
    public Battlefield getBattlefield() {
        return battlefield;
    }

    public Player getPlayerA() {
        return playerA;
    }

    public Player getPlayerB() {
        return playerB;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public boolean isGameEnded() {
        return gameEnded;
    }
}
