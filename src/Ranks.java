public enum Ranks {
    Two(2),
    Three(3),
    Four(4),
    Five(5),
    Six(6),
    Seven(7),
    Eight(8),
    Nine(9),
    Ten(10),
    Jack(11),
    Queen(12),
    King(13),
    Ace(14);

    private final int power;

    Ranks(int power) {
        this.power = power;
    }
    public static Ranks fromPower(int power) {
        for (Ranks rank : values()) {
            if (rank.power == power) {
                return rank;
            }
        }
        throw new IllegalArgumentException("Invalid number: " + power);
    }
}
