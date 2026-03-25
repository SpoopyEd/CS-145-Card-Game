// Eduardo Aguilera
// CS145
// 1/20/26
// CardProgram, plays a card game where the user gets dealt a card and they have to guess if their card is higher or lower than the programs
import java.util.Scanner; 
public class CardProgram {
   public static Scanner input = new Scanner(System.in);  // Create a Scanner object
   public static void main(String[] args) {
      System.out.println("Welcome to the game, I will deal you a card and I will deal me a card. " +
      "You will then guess if yours is higher or lower than mine. If you're correct you get a point " +
      "This will continue until you want out or we run out of cards in the deck"); // introduction
      game();
   }
   public static char highOrLow(Card uCard, Card pCard) { // pCard uCard, uPoint pPoint point parameter
      char winner = 'a';
      boolean hl = true; // higher or lower input loop check
      Card higherCard; // stores the higher card when comparing
      String uInput; // stores the user input
      while (hl == true) {
         System.out.println("So what'll it be, is yours higher (H) or lower (L) than mine?");
         uInput = input.nextLine();
         if (uInput.equals("H")) {
            hl = false;
            System.out.println("Higher selected");
            System.out.println("Your card: " + uCard.toString());
            System.out.println("My card: " + pCard.toString());
            higherCard = uCard.compare(pCard);
            if (higherCard == uCard) {
               System.out.println("Correct! you get points");
               winner = 'u';
            } else {
               System.out.println("Incorrect, I win");
               winner = 'p';
            }
         } else if (uInput.equals("L")){
            hl = false;
            System.out.println("Lower selected");
            System.out.println("Your card: " + uCard.toString());
            System.out.println("My card: " + pCard.toString());
            higherCard = uCard.compare(pCard);
            if (higherCard != uCard) {
               System.out.println("Correct! you get points");
               winner = 'u';
            } else {
               System.out.println("Incorrect, I win");
               winner = 'p';
            }
         } else {
            System.out.println("Input not recognized");
         }
      } hl = true; // resets higher or lower response check
      return winner;
   }
   public static boolean yesOrNo(int uPoints, int pPoints) {
      boolean yn = true; // continue yes or no
      String uInput; // stores the user input
      boolean gameOn = true;
      while (yn == true) {
         System.out.println("Would you like to continue? Yes (Y) or No (N)");
         uInput = input.nextLine();
         if (uInput.equals("Y")) {
            yn = false;
         } else if (uInput.equals("N")) {
            gameOn = false;
            yn = false;
            System.out.println("Final Score: ");
            System.out.println("Your points: " + uPoints);
            System.out.println("My points: " + pPoints);
         } else {
            System.out.println("Input not recognized");
         }
      } return gameOn;
   }
   public static void game() {
      char winner = 'a';
      int point = 1; // points given per correct guess
      int uPoints = 0; // user points
      int pPoints = 0; // program points
      boolean gameOn = true; // keeps track of if the player wants to continue the game
      DeckOfCards theDeckOfCards = new DeckOfCards(); // creates a deck of cards for the game
      theDeckOfCards.shuffle(); // shuffles the card deck
      while (gameOn == true) {
         Card uCard = theDeckOfCards.dealCard(); // card dealt to user
         System.out.println("Your card: " + uCard.toString()); // displays card to user
         Card pCard = theDeckOfCards.dealCard(); // card dealt to program
         // deal card to user, deal card to program
         if (uCard.value() == pCard.value()) {
            System.out.println("We dealt the same card value! next round gets an extra point");
            ++point; // adds an extra point for the next round
         } else {
            winner = highOrLow(uCard,pCard);
            switch (winner) {
               case 'u':
                  uPoints += point;
                  break;
               case 'p':
                  pPoints += point;
                  break;
            }
            point = 1; // resets point increases
            System.out.println("Your points: " + uPoints);
            System.out.println("My points: " + pPoints);
            // yn continue method
            gameOn = yesOrNo(uPoints,pPoints);
         }
      }
   }
}