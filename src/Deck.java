import java.util.Random;

public class Deck {
    private Card[] deck = new Card[52];

    public void createDeck() {
        int slot = 0;
        for (int suit = 1; suit < 5; suit++) {
            for (int rank = 2; rank < 15; rank++) {
                deck[slot] = new Card(suit, rank);
                slot++;
            }

        }
    }

    public void printDeck() {
        for (int i = 0; i < 52; i++) {
            System.out.println(deck[i]);
        }
    }

    public void shuffleDeck() {
        Random random = new Random();

        for (int i = deck.length - 1; i > 0; i--) {
            int randomIndex = random.nextInt(i + 1);

            Card temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }
}
