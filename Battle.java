import util.*;
import warrior.*;
import armour.*;
import weapon.*;
import item.*;
import java.util.Scanner;
import java.security.SecureRandom;

public class Battle {
    private static Ink ink = new Ink();
    private static Scanner nInput = new Scanner(System.in);
    private static SecureRandom randNum = new SecureRandom();
    
    private static Warrior pWarrior; 
    private static Armour pArmour;
    private static Weapon pWeapon;
    private static Warrior eWarrior; 
    private static Armour eArmour;
    private static Weapon eWeapon;
    
    private static boolean gameOver = false;
    private static boolean isPlayerTurn = true;
    private static String winner = "Player";
    private static int playerDamageTaken = 0;
    private static int enemyDamageTaken = 0;

    public static void main(String[] args) {
        ink.printWelcome();
        
        // Player Setup
        ink.printWarriorSelectionMenu();
        createWarrior(nInput.nextInt());
        ink.printArmourSelectionMenu();
        createArmour(nInput.nextInt());
        ink.printWeaponSelectionMenu();
        createWeapon(nInput.nextInt());

        isPlayerTurn = false; // Set to false to setup enemy

        // Enemy Setup
        createWarrior(randNum.nextInt(3) + 1);
        createArmour(randNum.nextInt(3) + 1);
        createWeapon(randNum.nextInt(3) + 1);

        ink.printStats(pWarrior, pArmour, pWeapon, eWarrior, eArmour, eWeapon);
        isPlayerTurn = true; // Start game with player

        // Main Game Loop
        while(!gameOver) {

            if(isPlayerTurn) { 
                ink.printActionMenu();
                int actionType = nInput.nextInt(); 

                switch (actionType) {
                    case 1: executeCombatRound(); break;
                    case 2: printUseItemMenu(); break;
                    case 3: handleMerchant(); break;
                    case 4: ink.printInventory(pWarrior, pArmour, pWeapon); break;
                    default: System.out.println("Invalid Choice"); break;
                } 
            }
        } 

        if (winner.equals("Player")) {
            // Award random gold between 50 and 150
            int goldWon = randNum.nextInt(101) + 50; 
            pWarrior.setCurrentGold(pWarrior.getCurrentGold() + goldWon);
        } else {
            // Lose random gold between 10 and 40
            int goldLost = randNum.nextInt(31) + 10;
            int currentBalance = pWarrior.getCurrentGold();
            
            // Ensure gold doesn't go below zero
            int finalBalance = Math.max(0, currentBalance - goldLost);
            pWarrior.setCurrentGold(finalBalance);
            
        }

        ink.printGameOver(winner);
    } 

    private static void executeCombatRound() {
        // Reset trackers for this specific round
        int pDamageToEnemy = 0;
        int eDamageToPlayer = 0;

        // --- PART 1: PLAYER ATTACKS ---
        if (randNum.nextInt(100) >= (eWarrior.getDexterity() / 4)) {
            double mitigation = 100.0 / (100.0 + eArmour.getProtectionAmount());
            pDamageToEnemy = (int)(pWeapon.strike(pWarrior, pArmour, pWeapon) * mitigation);
            pDamageToEnemy = Math.max(5, pDamageToEnemy);
            eWarrior.takeDamage(pDamageToEnemy);
        } else {
            System.out.println(Color.ANSI_RED + "The Enemy dodged your attack!" + Color.ANSI_RESET);
        }

        // Check if enemy died before they can even strike back
        if (eWarrior.getHealth() <= 0) {
            gameOver = true;
            winner = "Player";
        } 
        
        // --- PART 2: ENEMY ATTACKS (Only if still alive) ---
        if (!gameOver) {
            if (randNum.nextInt(100) >= (pWarrior.getDexterity() / 4)) {
                double mitigation = 100.0 / (100.0 + pArmour.getProtectionAmount());
                eDamageToPlayer = (int)(eWeapon.strike(eWarrior, eArmour, eWeapon) * mitigation);
                eDamageToPlayer = Math.max(5, eDamageToPlayer);
                pWarrior.takeDamage(eDamageToPlayer);
            } else {
                System.out.println(Color.ANSI_GREEN + "You dodged the enemy attack!" + Color.ANSI_RESET);
            }

            if (pWarrior.getHealth() <= 0) {
                gameOver = true;
                winner = "Enemy";
            }
        }

        // --- PART 3: LOOT AND GOLD CHANGES ---

        int goldChange = 0;
            if (!gameOver) {
                if (pDamageToEnemy > eDamageToPlayer) { // Only gain if you win the trade
                    int lootRoll = randNum.nextInt(100);
                    if (lootRoll > 85) { // 15% chance for big find
                        goldChange = randNum.nextInt(101) + 100;
                    } else {
                        goldChange = randNum.nextInt(31) + 20;
                    }
                } else if (eDamageToPlayer > pDamageToEnemy) { // Lose gold if you take more damage
                    goldChange = -(randNum.nextInt(16) + 5);
                }
                
                pWarrior.setCurrentGold(Math.max(0, pWarrior.getCurrentGold() + goldChange));
            }


        // --- PART 4: SUMMARY & SOUND ---
        ink.printResult(pWarrior, eWarrior, eDamageToPlayer, pDamageToEnemy, goldChange);
        
        Sound sound = new Sound();
        // Victory sound only if you did more damage AND didn't die!
        boolean isRoundWin = (pDamageToEnemy > eDamageToPlayer) && (pWarrior.getHealth() > 0);
        sound.playResultSound(isRoundWin);
    }

    private static void handleMerchant() {
        boolean shopping = true;
        while (shopping) {
            ink.printMerchantMenu(pWarrior); 
            int merchantChoice = nInput.nextInt();
        
            switch (merchantChoice) {
                case 1: buyItem(50, new TitaniumHelmet()); break;
                case 2: buyItem(200, new InvisibilityCloak()); break;
                case 3: buyItem(100, new ThrowingKnives()); break;
                case 4: buyItem(150, new StinkBomb()); break;
                case 5: buyItem(250, new HealingElixir()); break;
                case 6: buyItem(50, new ManaPacket()); break;
                case 7: buyItem(100, new LaughingGas()); break;
                case 8: buyItem(150, new LevitationShoes()); break; 
                case 9: shopping = false; break;
                default: System.out.println("Invalid choice."); break;
            }

            if (shopping) {
                System.out.println(Color.ANSI_YELLOW + "\nMerchant: 'Anything else for you today?' " + Color.ANSI_RESET);
            }
        }   
        System.out.println(Color.ANSI_YELLOW + "Merchant says: 'Pleasure doing business!'" + Color.ANSI_RESET);
    }

    // Helper Methods
    
    private static void printInventory() { 
            ink.printInventory(pWarrior, pArmour, pWeapon);
        }
        
    private static void printUseItemMenu() { 
        ink.printUseItemMenu(pWarrior); 
            
        if (!pWarrior.getInventory().isEmpty()) {
            int choice = nInput.nextInt() - 1; 
            if (choice >= 0 && choice < pWarrior.getInventory().size()) {
                Item selectedItem = pWarrior.getInventory().get(choice);
                selectedItem.applyEffect(pWarrior, eWarrior, pArmour, eArmour);
                pWarrior.getInventory().remove(choice);
            }
        }
    }

    private static void buyItem(int cost, Item item) {
        if (pWarrior.getCurrentGold() >= cost) {
            pWarrior.setCurrentGold(pWarrior.getCurrentGold() - cost);
            pWarrior.addItemToInventory(item);
            System.out.println(Color.ANSI_YELLOW + "Merchant: 'Excellent choice! It's in your inventory.'" + Color.ANSI_RESET);
        } else {
            System.out.println(Color.ANSI_YELLOW + "Merchant: 'You're short on coin, friend!'" + Color.ANSI_RESET);
        }
    }

    private static void createWarrior(int choice) {
        switch (choice) {
            case 1: pWarrior = isPlayerTurn ? new Human() : pWarrior; eWarrior = !isPlayerTurn ? new Human() : eWarrior; break;
            case 2: pWarrior = isPlayerTurn ? new Elf() : pWarrior; eWarrior = !isPlayerTurn ? new Elf() : eWarrior; break;
            case 3: pWarrior = isPlayerTurn ? new Orc() : pWarrior; eWarrior = !isPlayerTurn ? new Orc() : eWarrior; break;
        }
    }

    private static void createArmour(int choice) {
        switch (choice) {
            case 1: pArmour = isPlayerTurn ? new Leather() : pArmour; eArmour = !isPlayerTurn ? new Leather() : eArmour; break;
            case 2: pArmour = isPlayerTurn ? new Chainmail() : pArmour; eArmour = !isPlayerTurn ? new Chainmail() : eArmour; break;
            case 3: pArmour = isPlayerTurn ? new Platemail() : pArmour; eArmour = !isPlayerTurn ? new Platemail() : eArmour; break;
        }
    }
    
    private static void createWeapon(int choice) {
        switch (choice) {
            case 1: pWeapon = isPlayerTurn ? new Dagger() : pWeapon; eWeapon = !isPlayerTurn ? new Dagger() : eWeapon; break;
            case 2: pWeapon = isPlayerTurn ? new Sword() : pWeapon; eWeapon = !isPlayerTurn ? new Sword() : eWeapon; break;
            case 3: pWeapon = isPlayerTurn ? new Axe() : pWeapon; eWeapon = !isPlayerTurn ? new Axe() : eWeapon; break;
        }
    }
}