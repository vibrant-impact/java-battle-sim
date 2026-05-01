
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;


public class LevitationShoes extends Item {
    public LevitationShoes() {
        super("Levitation Shoes", 150);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Dexterity
        player.setDexterity(player.getDexterity() + 50);
        // 2. Increase Player Protection
        pArmour.setProtectionAmount(pArmour.getProtectionAmount() + 20);

        System.out.println(Color.ANSI_PURPLE + "❗ You feel light as a feather! 🪶" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your dexterity and protection have increased!" + Color.ANSI_RESET);
    }
}    