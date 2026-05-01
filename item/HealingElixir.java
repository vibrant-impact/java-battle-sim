
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;

public class HealingElixir extends Item {
    public HealingElixir() {
        super("Healing Elixir", 250);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Health
        player.setHealth(player.getHealth() + 75);

        System.out.println(Color.ANSI_PURPLE + "💪 You drink the elixir and feel rejuvenated! ⚡⚡⚡" + Color.ANSI_RESET);
        System.out.printf(Color.ANSI_PURPLE + "Your health is now %d.%n" + Color.ANSI_RESET, player.getHealth());
    }
}