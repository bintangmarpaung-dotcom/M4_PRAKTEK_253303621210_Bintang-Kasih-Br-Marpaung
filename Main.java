public class Main {
    public static void main(String[] args) {
        // Instansiasi objek Goblin dan Dragon
        Goblin kroco = new Goblin("Goblin Hijau", 50);
        Dragon boss = new Dragon("Naga Hitam", 1000, 250);

        // Memanggil method yang sudah di-override
        System.out.println("--- Monster Faction ---");
        kroco.monsterSound();
        boss.monsterSound();
    }
}