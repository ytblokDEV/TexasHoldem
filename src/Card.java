public class Card {
    private Suits suit;
    private Ranks rank;

    public Card(Suits suit, Ranks rank){
        this.suit = suit;
        this.rank = rank;
    }

    public Card(int suitPower, int rankPower) {
        this(Suits.fromPower(suitPower), Ranks.fromPower(rankPower));
    }

    public void printCardParams(){
        System.out.println(rank + " of " + suit);
    }

    public String toString() {
        return rank + " of " + suit;
    }
}
