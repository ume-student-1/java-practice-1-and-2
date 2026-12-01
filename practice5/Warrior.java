public class Warrior extends Character {

    public Warrior(String name, int health) {
        super(name, health);
    }

    @Override
    public void attack(Character target) {
        int damage = 15;

        if (target instanceof Warrior) {
            damage /= 2;
        }

        System.out.println(
            "Воин " + getName() + " атакует " +
            target.getName() + "! Урон: " + damage
        );

        target.setHealth(target.getHealth() - damage);
    }
}