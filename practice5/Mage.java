import java.util.Random;

public class Mage extends Character {
    private int mana;
    private Random random = new Random();

    public Mage(String name, int health, int mana) {
        super(name, health);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = Math.max(0, mana);
    }

    @Override
    public void attack(Character target) {
        if (mana < 10) {
            System.out.println(
                "Маг " + getName() +
                " не может атаковать: мало маны!"
            );
            return;
        }

        int damage = random.nextInt(16) + 10;

        setMana(mana - 10);

        target.setHealth(target.getHealth() - damage);

        System.out.println(
            "Маг " + getName() + " атакует " +
            target.getName() + "! Урон: " + damage +
            ". Осталось маны: " + mana
        );
    }
}