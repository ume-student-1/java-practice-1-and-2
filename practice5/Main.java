public class Main {
    public static void main(String[] args) {
        Warrior warrior1 = new Warrior("БЕЛКА", 100);
        Warrior warrior2 = new Warrior("ИИСУС", 100);

        Mage mage1 = new Mage("игрок по бильярду", 80, 100);
        Mage mage2 = new Mage("нежин", 80, 100);

        Arena arena = new Arena();

        arena.addParticipant(warrior1);
        arena.addParticipant(warrior2);
        arena.addParticipant(mage1);
        arena.addParticipant(mage2);

        arena.startBattle();

        System.out.println(
            "\nОбщее количество боёв: " +
            Arena.getTotalBattles()
        );
    }
}