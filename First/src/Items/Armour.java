package Items;

public enum Armour {
    NONE(0,0), SACRED_MANTLE(50,100), WOODEN_SET(100,200);
    private final int value;
    private final int cost;

    Armour (int value, int cost) {
        this.value = value;
        this.cost = cost;
    }
    public int getHP() {
        return value;
    }
    public int getArmourCost(){
        return cost;
    }
}
