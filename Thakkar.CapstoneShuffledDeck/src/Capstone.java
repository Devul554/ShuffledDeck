import java.util.Random;
import javax.swing.JOptionPane;

public class Capstone {

    public Capstone() {
        String[] theDeck;
        String[] ranks = { "ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king" };
        String[] suits = { "clubs", "diamonds", "harts", "spades" };

        ranks = changeRanks(ranks);
        suits = changeSuits(suits);

        theDeck = createDeckOfCards(suits, ranks);

        theDeck = addRanksToTheDeck(theDeck, ranks);

        theDeck = addSuitsToTheDeck(theDeck, suits, ranks.length);
        displayTheDeck(theDeck, "the unshuffled deck\n\n");

        theDeck = shuffleTheDeck(theDeck);
        displayTheDeck(theDeck, "the shuffled deck\n\n");
    }

    public String[] changeRanks(String[] ranks) {
        String userInput;
        int numElements;

        String output = "the ranks are:\n";
        for (int n = 0; n < ranks.length; n++) {
            output += ranks[n] + ", ";
        }

        output = output.substring(0, output.length() - 2);  // To remove the last comma and space (...,king)
        output += "\nDo you want to change the ranks?\n['y' or 'n']";

        do {
            userInput = JOptionPane.showInputDialog(output);
            userInput = userInput.toLowerCase();
        } while (!(userInput.length() == 0 || userInput.charAt(0) == 'n' || userInput.charAt(0) == 'y'));

        if (userInput.length() == 0 || userInput.charAt(0) == 'n') {
            return ranks;
        }

        output = "how many ranks will you input?";
        userInput = JOptionPane.showInputDialog(output);
        numElements = Integer.parseInt(userInput);

        ranks = new String[numElements];

        for (int n = 0; n < ranks.length; n++) {
            output = "please input rank #" + (n + 1);
            userInput = JOptionPane.showInputDialog(output);
            ranks[n] = userInput;
        }

        return ranks;
    }

    public String[] changeSuits(String[] suits) {
        String userInput;
        int numElements;

        String output = "the suits are:\n";
        for (int n = 0; n < suits.length; n++) {
            output += suits[n] + ", ";
        }

        output = output.substring(0, output.length() - 2);
        output += "\nDo you want to change the suits?\n['y' or 'n']";

        do {
            userInput = JOptionPane.showInputDialog(output);
            userInput = userInput.toLowerCase();
        } while (!(userInput.length() == 0 || userInput.charAt(0) == 'n' || userInput.charAt(0) == 'y'));

        if (userInput.length() == 0 || userInput.charAt(0) == 'n') {
            return suits;
        }

        output = "how many suits will you input?";
        userInput = JOptionPane.showInputDialog(output);
        numElements = Integer.parseInt(userInput);

        suits = new String[numElements];

        for (int n = 0; n < suits.length; n++) {
            output = "please input suit #" + (n + 1);
            userInput = JOptionPane.showInputDialog(output);
            suits[n] = userInput;
        }

        return suits;
    }

    public String[] createDeckOfCards(String[] suits, String[] ranks) {
        String[] theDeck;

        theDeck = new String[suits.length * ranks.length];  //52 cards

        return theDeck;
    }

    public String[] addRanksToTheDeck(String[] theDeck, String[] ranks) {
        for (int n = 0, p = 0; n < theDeck.length; n++, p++) {
            if (p > ranks.length - 1) { // If the index is greater than the length of the ranks array, reset the index to 0
                p = 0;
            }

            theDeck[n] = ranks[p];
        }

        return theDeck;
    }

    public String[] addSuitsToTheDeck(String[] theDeck, String[] suits, int ranksLength) {
        for (int n = 0, p = -1; n < theDeck.length; n++) { // -1 because the first suit is at index 0, dont want to skip the first suit p will increment before the first suit is added
            if (n % ranksLength == 0) {
                p++;
            }

            theDeck[n] += " " + suits[p];
        }

        return theDeck;
    }

    public int obtainOneRandomNumber(int deckLength) {
        Random r = new Random();

        int theRandomNumber = r.nextInt();

        theRandomNumber = theRandomNumber % deckLength;
        if (theRandomNumber < 0) {
            theRandomNumber *= -1;
        }

        return theRandomNumber;
    }

    public String[] shuffleTheDeck(String[] theDeck) {
        int elementNumber;
        String[] theShuffledDeck = new String[theDeck.length];

        for (int theShuffledDeckElementNumber = 0; theShuffledDeckElementNumber < theDeck.length; theShuffledDeckElementNumber++) {
            elementNumber = obtainOneRandomNumber(theDeck.length);

            while (theDeck[elementNumber] == "-1") {    
                elementNumber++;
                if (elementNumber == theDeck.length) {  //if last element is -1, we dont want to go out of bounds as it will increment.
                    elementNumber = 0;
                }
            }

            theShuffledDeck[theShuffledDeckElementNumber] = theDeck[elementNumber];
            theDeck[elementNumber] = "-1";
        }
        return theShuffledDeck;
    }

    public void displayTheDeck(String[] theDeck, String message) {
        String output = message;

        for (int n = 0; n < theDeck.length; n++) {
            output += theDeck[n] + ", ";

            if (n > 0 && (n + 1) % 13 == 0)
                output += "\n";
        }

        JOptionPane.showMessageDialog(null, output);
    }
}
