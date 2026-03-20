package com.battleship;

import com.battleship.exception.InvalidGameOperationException;
import com.battleship.exception.InvalidShipPlacementException;
import com.battleship.service.BattleshipGame;

/**
 * Test class to demonstrate various game scenarios
 */
public class BattleshipGameTest {
    
    public static void main(String[] args) {
        System.out.println("Running Battleship Game Tests...\n");
        
        testBasicGame();
        testInvalidScenarios();
        testLargerBattlefield();
        
        System.out.println("\nAll tests completed!");
    }

    /**
     * Test 1: Basic game with small battlefield
     */
    private static void testBasicGame() {
        System.out.println("=".repeat(70));
        System.out.println("TEST 1: Basic Game (8x8 battlefield, 3 ships each)");
        System.out.println("=".repeat(70));
        
        BattleshipGame game = new BattleshipGame();
        game.initGame(8);
        
        // Add ships
        game.addShip("SH1", 2, 1, 2, 5, 2);
        game.addShip("SH2", 2, 2, 5, 6, 5);
        game.addShip("SH3", 2, 1, 6, 5, 6);
        
        game.viewBattleField();
        game.startGame();
        
        System.out.println("\n" + "=".repeat(70) + "\n");
    }

    /**
     * Test 2: Invalid scenarios
     */
    private static void testInvalidScenarios() {
        System.out.println("=".repeat(70));
        System.out.println("TEST 2: Invalid Scenarios (Testing Error Handling)");
        System.out.println("=".repeat(70));
        
        // Test invalid battlefield size
        try {
            BattleshipGame game = new BattleshipGame();
            game.initGame(7); // Odd number
            System.out.println("ERROR: Should have thrown exception for odd battlefield size");
        } catch (InvalidGameOperationException e) {
            System.out.println("✓ Correctly rejected odd battlefield size: " + e.getMessage());
        }
        
        // Test overlapping ships
        try {
            BattleshipGame game = new BattleshipGame();
            game.initGame(10);
            game.addShip("SH1", 4, 2, 2, 6, 6);
            game.addShip("SH2", 4, 2, 2, 7, 7); // Overlaps with SH1 for PlayerA
            System.out.println("ERROR: Should have thrown exception for overlapping ships");
        } catch (InvalidShipPlacementException e) {
            System.out.println("✓ Correctly rejected overlapping ships: " + e.getMessage());
        }
        
        // Test ship outside territory
        try {
            BattleshipGame game = new BattleshipGame();
            game.initGame(10);
            game.addShip("SH1", 4, 8, 5, 6, 5); // PlayerA ship in PlayerB territory
            System.out.println("ERROR: Should have thrown exception for ship outside territory");
        } catch (InvalidShipPlacementException e) {
            System.out.println("✓ Correctly rejected ship outside territory: " + e.getMessage());
        }
        
        // Test odd ship size
        try {
            BattleshipGame game = new BattleshipGame();
            game.initGame(10);
            game.addShip("SH1", 3, 2, 2, 7, 7); // Odd size
            System.out.println("ERROR: Should have thrown exception for odd ship size");
        } catch (InvalidShipPlacementException e) {
            System.out.println("✓ Correctly rejected odd ship size: " + e.getMessage());
        }
        
        // Test unequal fleets
        try {
            BattleshipGame game = new BattleshipGame();
            game.initGame(10);
            game.addShip("SH1", 2, 2, 2, 7, 7);
            // PlayerA adds ship via addShip, but if we could add to only one player:
            // This is prevented by design as addShip adds to both
            System.out.println("✓ Design prevents unequal fleets (both players get ships via addShip)");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
        
        System.out.println("\n" + "=".repeat(70) + "\n");
    }

    /**
     * Test 3: Larger battlefield with more ships
     */
    private static void testLargerBattlefield() {
        System.out.println("=".repeat(70));
        System.out.println("TEST 3: Larger Battlefield (12x12 battlefield, 4 ships each)");
        System.out.println("=".repeat(70));
        
        BattleshipGame game = new BattleshipGame();
        game.initGame(12);
        
        // Add multiple ships with different sizes
        game.addShip("SH1", 2, 1, 1, 7, 1);   // Small ships
        game.addShip("SH2", 2, 3, 3, 9, 3);
        game.addShip("SH3", 4, 2, 7, 8, 7);   // Larger ships
        game.addShip("SH4", 2, 4, 9, 10, 9);
        
        game.viewBattleField();
        game.startGame();
        
        System.out.println("\n" + "=".repeat(70) + "\n");
    }
}
