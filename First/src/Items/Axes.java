package Items;

public enum Axes {
    TWO_HANDED_AXE(3), COPPER_AXE(4), IRON_AXE(5);
    private final int value;
    Axes (int value) {
        this.value = value;
    }
    public int getDamage() {
        return value;
    }
}
