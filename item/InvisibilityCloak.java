
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;


public class InvisibilityCloak extends Item {
    public InvisibilityCloak() {
        super("Invisibility Cloak", 200);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Dexterity
        player.setDexterity(player.getDexterity() + 40);
        // 2. Increase Player Protection
        pArmour.setProtectionAmount(pArmour.getProtectionAmount() + 40);

        System.out.println(Color.ANSI_PURPLE + "❗ The element of SURPRISE is on your side! 😯" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your dexterity and protection have increased by 40!" + Color.ANSI_RESET);
    }
}    