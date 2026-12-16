public enum Suits {
    Clubs(4),
    Spades(3),
    Hearts(2),
    Diamonds(1);


    private final int power;

    Suits(int power) {
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    public static Suits fromPower(int power) {
        for (Suits suit : values()) {
            if (suit.power == power) {
                return suit;
            }
        }
        throw new IllegalArgumentException("Invalid number: " + power);
    }
}