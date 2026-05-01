
package item;
import warrior.Warrior;
import armour.Armour;
import util.Color;


public class ManaPacket extends Item {
    public ManaPacket() {
        super("Mana Packet", 50);
    }

    @Override
    public void applyEffect(Warrior player, Warrior enemy, Armour pArmour, Armour eArmour) {
        // 1. Increase Player Dexterity
        player.setDexterity(player.getDexterity() + 20);
        // 2. Increase Player Health
        player.setHealth(player.getHealth() + 20);

        System.out.println(Color.ANSI_PURPLE + "❗ You feel a surge of mana! 💪" + Color.ANSI_RESET);
        System.out.println(Color.ANSI_PURPLE + "Your dexterity and health have increased!" + Color.ANSI_RESET);
    }
}    
