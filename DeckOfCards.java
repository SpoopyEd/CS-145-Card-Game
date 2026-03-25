// Eduardo Aguilera
// CS145
// 1/20/26
// DeckOfCards class, creates a deck of cards and houses methods that change the deck of cards
import java.security.SecureRandom;
class DeckOfCards { // and that
    private static final SecureRandom randomNumbers = new SecureRandom();
    private static final int NUMBER_OF_CARDS = 52;

    private Card[] deck = new Card[NUMBER_OF_CARDS]; // creates an array of 52 cards
    private int currentCard = 0; // index of next Card to be dealt (0 - 51)

    // constructor fills deck of Cards
    public DeckOfCards() { 
        String[] faces = {"Ace", "Deuce", "Three", "Four", "Five", "Six",
                "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        // populate deck with Card objects
        for (int count = 0; count < deck.length; count++) {
            deck[count] = new Card(faces[count % 13], suits[count / 13]);
        }
    }
    public void printCards() { // method used to print out array of cards
        for (int i = 0; i < deck.length; i++) {
            System.out.printf("%-19s", deck[i]);

            if ((i + 1) % 4 == 0) { // output a new line after every fourth Card
                System.out.println();
            }
        }
        System.out.println();
    }
    // shuffle deck of Cards with one-pass algorithm
    public void shuffle() {
        currentCard = 0;

        for (int first = 0; first < deck.length; first++) {
            int second = randomNumbers.nextInt(NUMBER_OF_CARDS);

            // swap current Card with randomly selected Card
            Card temp = deck[first];
            deck[first] = deck[second];
            deck[second] = temp;
        }
    }

    // deal one card
    public Card dealCard() {
        if (currentCard < deck.length) {
            return deck[currentCard++]; // return current Card in array
        } else {
            return null; // return null to indicate that all Cards were dealt
        }
    }
}