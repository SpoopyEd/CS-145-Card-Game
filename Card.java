// Eduardo Aguilera
// CS145
// 1/20/26
// Card class, creates cards with a face and a suit
public class Card {
    private final String face; // face of card ("Ace", "Deuce", ...)
    private final String suit; // suit of card ("Hearts", "Diamonds", etc.)
    private String[] faces = {"Ace", "Deuce", "Three", "Four", "Five", "Six", // added to determine value within card class
                "Seven", "Eight", "Nine", "Ten", "Jack", "Queen", "King"};

   // two-argument constructor initializes card's face and suit
    public Card(String cardFace, String cardSuit) {
      this.face = cardFace; // initialize face of card
      this.suit = cardSuit; // initialize suit of card
    }

   // return String representation of Card
    public String toString() {
        return face + " of " + suit;
    }

    public int value() { // finds the integer value of a face
        int value = 0; // initialize
        for (int count = 0; count < faces.length; count++) { // until it compares to all faces
            if (this.face.equals(faces[count])) {
                value = count + 1; // makes the value the integer equivalent of the face string
            } else { // if no match then move on
            }
        }
        return value;
    }
    public Card compare(Card pCard) { // compares this card (uCard) to another card (pCard)
        if (this.value() < pCard.value()) { // if user card is less than program card
            return pCard; // return program card
        } else if (this.value() > pCard.value()) { // if user card bigger than program card
            return this; // return user card
        } else { // if theres another case (which there shouldn't be because compare is never used when they are equal)
            System.out.println("This isn't supposed to be possible");
            return null;
        }
    }
}
