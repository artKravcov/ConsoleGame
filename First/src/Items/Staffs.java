package Items;

public enum Staffs {
    HOLY_STAFF(-1), COPPER_STAFF(0), IRON_STAFF(1);
    private final int value;
    Staffs (int value) {
        this.value = value;
    }
    public int getDamage() {
        return value;
    }
}
