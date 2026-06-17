public enum FactorulZonal {
    
    I(1), II(2), III(3), IV(4);

    private final int value;

    FactorulZonal(int value) {
        this.value = value;
    }   

    public int getValue() {
        return value;
    }
}
