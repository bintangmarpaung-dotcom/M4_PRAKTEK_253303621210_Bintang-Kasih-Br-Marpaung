public class Monster {
    // Protected agar bisa diakses langsung oleh subclass
    protected String name;
    protected int baseHp;

    // Constructor induk
    public Monster(String name, int baseHp) {
        this.name = name;
        this.baseHp = baseHp;
    }

    public void monsterSound() {
        System.out.println("Grooaarrr! Monster mendekat!");
    }
}