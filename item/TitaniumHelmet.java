
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;

public class TitaniumHelmet extends Item {
    public TitaniumHelmet() {
        super("Titanium Helmet", 50);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Protection
        pArmour.setProtectionAmount(pArmour.getProtectionAmount() + 25);

        System.out.println(Color.ANSI_PURPLE + "❗ Your noggin is now protected by titanium! ⚡⚡⚡" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your protection has increased by 25!" + Color.ANSI_RESET);
    }
}
