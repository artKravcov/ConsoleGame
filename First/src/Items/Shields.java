package Items;

public enum Shields {
    NONE(0), WOODEN_SHIELD(1), COPPER_SHIELD(3), HOLY_LOCKET(1);
    private final int value;
    Shields (int value) {
        this.value = value;
    }
    public int getArmour() {
        return value;
    }
}
