import java.util.ArrayList;
import java.util.Random;

public class Arena {
    private static int totalBattles = 0;

    private ArrayList<Character> participants;
    private Random random = new Random();

    public Arena() {
        participants = new ArrayList<>();
    }

    public void addParticipant(Character c) {
        participants.add(c);
    }

    public static int getTotalBattles() {
        return totalBattles;
    }

    private int countAlive() {
        int count = 0;

        for (Character character : participants) {
            if (character.isAlive()) {
                count++;
            }
        }

        return count;
    }

    private Character selectTarget(Character attacker) {
        ArrayList<Character> targets = new ArrayList<>();

        for (Character character : participants) {
            if (character.isAlive() && character != attacker) {
                targets.add(character);
            }
        }

        if (targets.isEmpty()) {
            return null;
        }

        return targets.get(random.nextInt(targets.size()));
    }

    public void startBattle() {
        if (countAlive() < 2) {
            System.out.println("Zедостаточно участников!");
            return;
        }

        totalBattles++;

        int round = 1;

        while (countAlive() >= 2) {
            System.out.println("\nраунд " + round);

            boolean damageDealt = false;

            for (Character attacker : participants) {
                if (!attacker.isAlive()) {
                    continue;
                }

                Character target = selectTarget(attacker);

                if (target == null) {
                    break;
                }

                int previousHealth = target.getHealth();

                attacker.attack(target);

                if (target.getHealth() < previousHealth) {
                    damageDealt = true;
                }

                if (!target.isAlive()) {
                    System.out.println(
                        target.getName() + " пал в бою."
                    );
                }
            }

            if (!damageDealt) {
                System.out.println("ничья.");
                break;
            }

            round++;
        }

        System.out.println("\nРезультаты сражения:");

        for (Character character : participants) {
            if (character.isAlive()) {
                if (countAlive() == 1) {
                    System.out.println(
                        "Победитель: " + character.getName()
                    );
                }

                System.out.println(
                    character.getName() +
                    " выжил. Здоровье: " +
                    character.getHealth()
                );
            } else {
                System.out.println(
                    character.getName() + " погиб."
                );
            }
        }
    }
}