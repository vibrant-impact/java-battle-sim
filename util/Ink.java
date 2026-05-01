
package util;
import warrior.*;
import armour.*;
import weapon.*;
import item.*;

public class Ink {

    public Ink() {}

    public void printWelcome() {
        System.out.println(Color.ANSI_CYAN + "\n════════════ ⋆★⋆ ════════════");
        System.out.println("   Welcome to Warsim 2026! ");
        System.out.println("════════════ ⋆★⋆ ════════════" + Color.ANSI_RESET);
    } // printWelcome()

    public void printActionMenu() {
        System.out.println(Color.ANSI_CYAN + "\nCHOOSE YOUR ACTION" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_CYAN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━" + Color.ANSI_RESET);
        System.out.printf(Color.ANSI_CYAN + "1) Attack\t\t2) Use Item%n");
        System.out.printf(Color.ANSI_CYAN + "3) Visit Merchant\t4) View Stats/Inventory%n" + Color.ANSI_RESET);
    } // printActionMenu()

    public void printResult(Warrior pWarrior, Warrior eWarrior, int pDamage, int eDamage, int goldChange) {
        System.out.println(Color.ANSI_CYAN + "\n═════════════════════ ROUND SUMMARY ═════════════════════" + Color.ANSI_RESET);
        System.out.printf(Color.ANSI_PURPLE + "PLAYER\t\t\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "ENEMY%n" + Color.ANSI_RESET);
        System.out.printf(Color.ANSI_PURPLE + "Hit for %d!\t\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Hit for %d!%n" + Color.ANSI_RESET, eDamage, pDamage);
        System.out.printf(Color.ANSI_PURPLE + "Health: %d\t\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Health: %d%n" + Color.ANSI_RESET, pWarrior.getHealth(), eWarrior.getHealth());
        
        // Display gold change
        if (goldChange > 0) {
            System.out.printf(Color.ANSI_PURPLE + "LOOT: You scavenged %d gold!%n" + Color.ANSI_RESET, goldChange);
        } else if (goldChange < 0) {
            System.out.printf(Color.ANSI_PURPLE + "LOSS: You dropped %d gold!%n" + Color.ANSI_RESET, Math.abs(goldChange));
        }

        System.out.printf(Color.ANSI_PURPLE + "WALLET: %d gold 💰%n" + Color.ANSI_RESET, pWarrior.getCurrentGold());
        System.out.println(Color.ANSI_CYAN + "─────────────────────────────────────────────────────────" + Color.ANSI_RESET);

        // 3. Logic to determine who "won" the round with Health check
        if (pWarrior.getHealth() <= 0) {
            System.out.println(Color.ANSI_RED + "💀  RESULT: FATAL BLOW! You have fallen.  💀" + Color.ANSI_RESET);
        } else if (eWarrior.getHealth() <= 0) {
            System.out.println(Color.ANSI_GREEN + "🏆   RESULT: DECISIVE VICTORY! Enemy slain. 🏆" + Color.ANSI_RESET);
        } else if (eDamage > pDamage) {
            System.out.println(Color.ANSI_GREEN + "⭐   RESULT: You dominated this exchange!  ⭐" + Color.ANSI_RESET);
        } else if (pDamage > eDamage) {
            System.out.println(Color.ANSI_RED + "⚠️   RESULT: The enemy gained ground!  ⚠️" + Color.ANSI_RESET);
        } else {
            System.out.println(Color.ANSI_YELLOW + "⚖️   RESULT: A perfectly even standoff!  ⚖️" + Color.ANSI_RESET);
        }

        System.out.println(Color.ANSI_CYAN + "═════════════════════════════════════════════════════════\n" + Color.ANSI_RESET);
    }

    public void printWarriorSelectionMenu() {
        System.out.println();
        System.out.println("1) Human");
        System.out.println("2) Elf");
        System.out.println("3) Orc");
    } // printWarriorSelectionMenu()

    public void printArmourSelectionMenu() {
        System.out.println();
        System.out.println("1) Leather");
        System.out.println("2) Chainmail");
        System.out.println("3) Platemail");
    } // printArmourSelectionMenu()

    public void printWeaponSelectionMenu() {
        System.out.println();
        System.out.println("1) Dagger");
        System.out.println("2) Sword");
        System.out.println("3) Axe");
    } // printWeaponSelectionMenu()

    public void printStats(
            Warrior pWarrior, Armour pArmour, Weapon pWeapon,
            Warrior eWarrior, Armour eArmour, Weapon eWeapon) {

        System.out.printf(
                Color.ANSI_PURPLE + "%nPlayer Stats(%s)\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Enemy Stats(%s)" + Color.ANSI_RESET, pWarrior.getClass().getSimpleName(), eWarrior.getClass().getSimpleName());
        System.out.println("\n═══════════════════════════════════════════════════");
        System.out.printf(
                Color.ANSI_PURPLE + "Health: %d\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Health: %d" + Color.ANSI_RESET, pWarrior.getHealth(), eWarrior.getHealth());
        System.out.printf(
                Color.ANSI_PURPLE + "%nStrength: %d\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Strength: %d" + Color.ANSI_RESET, pWarrior.getStrength(), eWarrior.getStrength());
        System.out.printf(
                Color.ANSI_PURPLE + "%nDexterity: %d\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Dexterity: %d" + Color.ANSI_RESET, pWarrior.getDexterity(), eWarrior.getDexterity());
        System.out.printf(
                Color.ANSI_PURPLE + "%nArmour: %s\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Armour: %s" + Color.ANSI_RESET, pArmour.getArmourType(), eArmour.getArmourType());
        System.out.printf(
                Color.ANSI_PURPLE + "%nProtection: %d\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Protection: %d%n" + Color.ANSI_RESET, pArmour.getProtectionAmount(), eArmour.getProtectionAmount());
        System.out.printf(
                Color.ANSI_PURPLE + "Weapon: %s\t\t" + Color.ANSI_RESET + Color.ANSI_BLUE + "Weapon: %s%n" + Color.ANSI_RESET, pWeapon.getWeaponType(), eWeapon.getWeaponType());
        System.out.printf(
                Color.ANSI_PURPLE + "Gold: %d" + Color.ANSI_RESET, pWarrior.getCurrentGold());
        System.out.println("\n═══════════════════════════════════════════════════");
    } // printStats()

    public void printMerchantMenu(Warrior pWarrior) {
        System.out.printf(Color.ANSI_PURPLE + "\n💰 WALLET: %d gold%n" + Color.ANSI_RESET, pWarrior.getCurrentGold());
        System.out.println(Color.ANSI_YELLOW + "═════════════════════════════════ ⋆★⋆ ═════════════════════════════════");
        System.out.println("                        The Merchant's Curio    ");
        System.out.println("═════════════════════════════════ ⋆★⋆ ═════════════════════════════════"  + Color.ANSI_RESET);
        System.out.printf("1) 🪖 Titanium Helmet\t\t 50G\t5) 🍷 Healing Elixir\t250G%n");
        System.out.printf("2) 🥼 Invisibility Cloak\t200G\t6) 🍚 Mana Packet\t 50G%n");
        System.out.printf("3) 🔪 Throwing Knives\t\t100G\t7) 🤪 Laughing Gas\t100G%n");
        System.out.printf("4) 🤢 Stink Bomb\t\t150G\t8) 👞 Levitation Shoes\t150G%n");
        
        System.out.println(Color.ANSI_YELLOW + "═══════════════════════════════════════════════════════════════════════" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_RED + "9) ❌ Exit Merchant" + Color.ANSI_RESET);
    }

    public void printInventory(Warrior pWarrior, Armour pArmour, Weapon pWeapon) {
        System.out.println(Color.ANSI_CYAN + "\n📊 CURRENT STATS & INVENTORY 📊");
        System.out.println("═══════════════════════════════════════════════════" + Color.ANSI_RESET);
        
        // Using %-15s to keep the labels aligned neatly
        System.out.printf(Color.ANSI_PURPLE + "%-15s %d%n", "Health:", pWarrior.getHealth());
        System.out.printf("%-15s %d%n", "Strength:", pWarrior.getStrength());
        System.out.printf("%-15s %d%n", "Dexterity:", pWarrior.getDexterity());
        System.out.printf("%-15s %d%n", "Protection:", pArmour.getProtectionAmount());
        System.out.printf("%-15s %d Gold%n" + Color.ANSI_RESET, "Wallet:", pWarrior.getCurrentGold());
        
        System.out.println(Color.ANSI_CYAN + "───────────────────────────────────────────────────" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Items in Pockets:" + Color.ANSI_RESET);

        if (pWarrior.getInventory().isEmpty()) {
            System.out.println(Color.ANSI_RED + "   (Your pockets are empty...)" + Color.ANSI_RESET);
        } else {
            for (Item item : pWarrior.getInventory()) {
                System.out.printf(Color.ANSI_PURPLE + " - %s%n" + Color.ANSI_RESET, item.getItemName());
            }
        }
        System.out.println(Color.ANSI_CYAN + "═══════════════════════════════════════════════════\n" + Color.ANSI_RESET);
    }

    public void printUseItemMenu(Warrior warrior) {
        System.out.println(Color.ANSI_CYAN + "\n══════════════════════════════════" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_CYAN + "    Which item will you use?    " + Color.ANSI_RESET);
        System.out.println(Color.ANSI_CYAN + "══════════════════════════════════" + Color.ANSI_RESET);

        if (warrior.getInventory().isEmpty()) {
            System.out.println(Color.ANSI_RED + "Nothing to use!" + Color.ANSI_RESET);
        } else {
            int count = 1;
            for (Item item : warrior.getInventory()) {
                System.out.printf("%d) %s%n", count++, item.getItemName());
            }
            System.out.println("");
            System.out.println(Color.ANSI_CYAN + "Enter the number of the item (or 0 to go back):" + Color.ANSI_RESET);
        }
    }

      
    public void printGameOver(String winner) {
        // printGameOver()
        if (winner.equals("Player")) {
            System.out.println(Color.ANSI_GREEN + """
                      ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⢟⣙⣷⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣿⡟⠘⣟⢷⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⢀⣤⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⣟⡞⠀⠀⠘⡿⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣤⡀⠀⠀⠀⠀
                    ⠀⠀⠀⢠⡟⠋⠈⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣰⡟⡝⠁⠀⠀⢀⠸⣜⣷⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡁⠹⢻⡆⠀⠀⠀
                    ⠀⠀⠀⠘⣧⠀⠀⢿⡄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⡿⣾⠁⠀⠀⠀⠈⣃⣹⡹⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⠃⠀⣸⠇⠀⠀⠀
                    ⣰⠾⢛⣛⡛⠇⠀⠈⢿⡄⠀⠀⣀⣀⣀⣤⡤⠤⠶⢖⣾⣿⣿⣿⣿⣏⡀⠀⠀⣠⣽⡿⣿⣟⣿⣿⣷⣶⣦⣤⣤⣤⣀⣀⡀⠀⢀⣾⠟⠀⠸⠟⢛⡛⠷⣆ 
                    ⣿⠀⠀⠉⠙⣧⠀⠀⢸⡇⠀⣿⠋⢩⠤⢒⣒⡛⠉⠉⠁⢰⡿⢋⣤⣬⡻⣦⢰⣟⣥⡤⣤⠙⡗⠀⠠⠉⠭⣽⣛⣚⢻⡝⣻⡆⢸⡇⠀⠀⢰⠛⠉⠁⠀⣹
                    ⢸⡷⣤⣤⡴⢻⡄⠰⣿⣷⠀⠙⢷⣌⠻⣌⠁⠀⠀⠀⠀⢸⣅⣿⣿⣿⣇⣿⠹⣿⣿⣿⣾⣇⣟⠀⠀⠀⠀⠀⢀⡴⢋⣴⠟⠁⢸⡿⠆⢀⣾⢧⣤⣤⢴⡏
                    ⠈⢿⣄⣄⣠⡾⢷⣘⣼⡟⠀⠀⠀⠹⣷⣌⠳⣄⠀⠀⠀⠈⢿⣿⣿⣿⡿⠁⠀⠙⢿⡿⣿⣇⠋⠀⠀⠀⢀⡴⢋⣴⡿⠃⠀⠀⢸⣯⣳⣼⢿⣄⣠⣄⣾⠃
                    ⠀⠀⢿⣏⣅⣀⣾⠿⠋⠀⠀⠀⠀⠀⠈⠻⣷⣄⠀⠀⠀⢀⣠⣾⣏⣈⣠⣤⣤⣀⣀⣰⣶⣭⡷⠀⠀⠀⢈⣴⡿⠋⠀⠀⠀⠀⠀⠙⠿⣷⣀⣨⣩⡿⠀⠀
                    ⠀⠀⠀⠉⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣷⡄⠀⠈⠹⣿⣷⣌⣉⣉⣉⣉⣡⣾⣿⠏⠃⠀⠀⣴⡟⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠛⠋⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⡇⠀⠀⠀⠙⢿⣿⣟⠛⣿⢛⣿⣿⠟⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠉⢛⠻⠟⠛⠋⠁⠀⠀⠀⠀⠀⢻⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣸⡇⠀⠀⠀⠀⠀⠀⢀⣤⡴⢶⣦⣄⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⣀⣴⡾⠛⠉⠀⠀⠈⠙⠿⣶⣄⡀⠀⠀⠀⢹⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣀⣠⡴⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⠻⢷⣤⣀⣼⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                                    """ + Color.ANSI_RESET);
            System.out.println(Color.ANSI_GREEN + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"  + Color.ANSI_RESET);
            System.out.println(Color.ANSI_GREEN + "          CONGRATULATIONS! Victory is yours!"  + Color.ANSI_RESET);
            System.out.println(Color.ANSI_GREEN + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"  + Color.ANSI_RESET);
            Sound sound = new Sound();
            sound.winnerSound();
        } else {
            System.out.println(Color.ANSI_RED + """
                                  ⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣤⣤⣤⣤⣄⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⠿⠟⠛⠉⠉⠉⠉⠉⠉⠉⠉⠛⠿⢿⣶⣤⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣴⡿⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠿⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣾⠟⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⣷⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⢰⣿⠋⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢿⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣾⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⣿⡄⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣿⠀⢰⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡄⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣿⡇⠀⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⠇⠀⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⣿⣇⢀⡿⠂⠀⣠⣶⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⢀⣠⣶⣿⣿⣿⣷⣤⡀⠀⢸⣆⢠⣿⠇⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣿⠁⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣦⠀⠀⠀⢠⣾⣿⣿⣿⣿⣿⣿⣿⣿⡄⠀⢻⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⡏⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⠋⠀⠀⠀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠸⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⠃⠀⠘⣿⣿⣿⣿⣿⣿⡿⠛⠁⠀⢀⡀⡀⠀⠀⠙⠻⣿⣿⣿⣿⣿⣿⠟⠀⠀⢻⡆⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⢠⠀⠀⠀⠉⠛⠋⠉⠁⠀⠀⠀⢠⣾⠁⣿⣆⠀⠀⠀⠀⠉⠉⠛⠉⠁⠀⠀⢰⣾⡷⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⣀⣀⣀⣀⡀⣿⡼⣄⠀⠀⠀⠀⢀⠄⠀⠀⠀⠀⣿⣿⡀⣿⣿⡇⠀⠀⠀⠀⣄⠀⠀⠀⠀⢀⣜⣽⠃⣀⣀⣀⣀⡀⠀⠀⠀⠀
                    ⠀⠀⢀⣼⣿⠛⠛⠛⣿⣌⠻⢿⣽⣟⣻⣭⣿⠀⠀⠀⠀⢀⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣮⣽⣟⣿⣥⠿⢫⣾⠟⠛⠙⢿⣿⡄⠀⠀⠀
                    ⠀⣀⣼⣿⠏⠀⠀⠀⠈⢻⣷⣄⠉⠉⠉⠉⣿⠀⢸⠇⠐⣿⠀⠀⣴⡄⠀⢰⠆⠈⢿⠀⣼⠉⠉⠉⠉⢀⣴⣿⠋⠀⠀⠀⠈⣿⣿⣄⠀⠀
                    ⣾⡿⠛⠁⠀⠀⠀⠀⠀⠀⠙⢿⣷⣄⠀⠀⢸⣷⣸⠀⠀⡼⠀⠀⣿⠁⠀⢸⡄⠀⢸⣠⡿⠀⠀⢀⣴⣿⠟⠁⠀⠀⠀⠀⠀⠈⠙⢻⣿⡆
                    ⢿⣷⡐⢤⣀⣀⣀⣀⣀⡀⠀⠀⠉⠻⣷⣦⣈⠻⣿⣧⣀⣇⠀⠀⣿⠀⠀⢸⣇⣠⣾⡿⢁⣠⣶⠿⠋⠁⠀⠀⣀⣀⣀⣀⣀⣀⢤⣸⣿⠃
                    ⠈⠙⠿⠿⠶⠶⢿⣷⣶⣬⣝⡲⢤⣀⠀⠉⠻⢿⣦⣝⡛⠻⠿⠿⠿⠿⠿⠿⠛⣋⣥⡾⠟⠋⠀⢀⣠⠴⣚⣭⣴⣾⣿⠷⠶⠿⠿⠛⠁⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⠻⢿⣷⣬⣗⡦⣄⡀⠈⠙⠻⣶⣤⣀⠀⠀⣠⣴⠾⠛⠉⠀⣀⡤⣖⣽⣵⡿⠟⠛⠉⠁⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠙⠻⢿⣾⣭⣒⢤⣀⠀⢉⣿⡷⠟⠋⠁⠀⣠⣴⣾⣽⣾⠟⠛⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠙⢿⣷⣾⡿⠛⠉⠀⢀⡠⣶⣿⣾⡿⠟⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣤⡶⠟⠋⠁⠀⣀⣴⣾⣷⡿⠟⠋⠉⠻⢷⣦⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⣠⣤⣤⠶⠟⠛⠉⠀⠀⠀⣠⣼⣿⠿⠛⠻⣿⣦⣄⡀⠀⠀⠈⠙⠻⠷⣦⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⢠⣾⡟⠋⠉⠀⠀⠀⠀⢀⣠⣴⡿⠟⠋⠁⠀⠀⠀⠀⠙⠛⢿⣷⣤⣀⠀⠀⠀⠀⠈⠉⠛⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⢸⣿⣄⣀⠀⠀⠀⢀⣴⣿⠟⠉⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠛⢿⣷⡄⠀⠀⠀⢀⣀⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠈⠙⢻⣿⡀⠀⠀⣾⡟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⡄⠀⠀⣸⣿⠛⠁⠀⠀⠀⠀⠀⠀⠀⠀
                    ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠻⠿⠿⠿⠟⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠹⠿⠿⠿⠟⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀

                    """  + Color.ANSI_RESET);
            System.out.printf(Color.ANSI_RED + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"  + Color.ANSI_RESET);
            System.out.printf(Color.ANSI_RED + "   Alas, you have been defeated. Better luck next time!"  + Color.ANSI_RESET);
            System.out.printf(Color.ANSI_RED + "\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n" + Color.ANSI_RESET);
            Sound sound = new Sound();
            sound.loserSound();
        }
    }
} // class