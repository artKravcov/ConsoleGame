package Items;

public enum Swords {
    WOODEN_SWORD(1),COPPER_SWORD(2),IRON_SWORD(3);
    private final int value;
    Swords (int value) {
        this.value = value;
    }
    public int getDamage() {
        return value;
    }
}
