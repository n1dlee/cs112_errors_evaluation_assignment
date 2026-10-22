import java.util.EmptyStackException;

public class TestFreecell {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean result) {
        if (result) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    private static void testCardStack() throws IllegalPlayException {
        check("IllegalPlayException stores its message",
                new IllegalPlayException("test message").getMessage().equals("test message"));
        Card aceClubs = new Card(0, 0);
        CardStack stack = new CardStack();
        try {
            stack.getTopCard();
            check("getTopCard on an empty stack throws", false);
        } catch (EmptyStackException e) {
            check("getTopCard on an empty stack throws", true);
        }
        try {
            stack.removeTopCard();
            check("removeTopCard on an empty stack throws", false);
        } catch (EmptyStackException e) {
            check("removeTopCard on an empty stack throws", true);
        }
        try {
            stack.canPlayFrom();
            check("empty stack cannot be played from", false);
        } catch (IllegalPlayException e) {
            check("empty stack cannot be played from",
                    e.getMessage().equals("You cannot play from an empty stack."));
        }
        try {
            stack.playTo((Card) null);
            check("null card throws NullPointerException", false);
        } catch (NullPointerException e) {
            check("null card throws NullPointerException", true);
        }
        try {
            stack.playTo((CardStack) null);
            check("null source stack throws NullPointerException", false);
        } catch (NullPointerException e) {
            check("null source stack throws NullPointerException", true);
        }
        try {
            stack.playTo(new CardStack());
            check("playing from an empty stack throws", false);
        } catch (IllegalPlayException e) {
            check("playing from an empty stack throws",
                    e.getMessage().equals("You cannot play from an empty stack."));
        }
        check("base stack accepts a card", stack.playTo(aceClubs));
        check("base stack allows a card to be removed", stack.canPlayFrom());
        check("base stack has correct contents", stack.toString().equals("AC"));
    }

    private static void testCell() throws IllegalPlayException {
        Card fiveSpades = new Card(4, 3);
        Card sixHearts = new Card(5, 2);
        Cell cell = new Cell();
        check("empty cell accepts a card", cell.playTo(fiveSpades));
        try {
            cell.playTo(sixHearts);
            check("full cell rejects another card", false);
        } catch (IllegalPlayException e) {
            check("full cell rejects another card",
                    e.getMessage().equals("Cells may only contain a single card.")
                    && cell.size() == 1);
        }
        try {
            cell.playTo((Card) null);
            check("cell rejects null", false);
        } catch (NullPointerException e) {
            check("cell rejects null", true);
        }
    }

    private static void testFoundation() throws IllegalPlayException {
        Card aceClubs = new Card(0, 0);
        Card twoClubs = new Card(1, 0);
        Card threeClubs = new Card(2, 0);
        Foundation foundation = new Foundation();
        try {
            foundation.playTo(twoClubs);
            check("foundation starts with an Ace", false);
        } catch (IllegalPlayException e) {
            check("foundation starts with an Ace",
                    e.getMessage().equals("The first foundation card must be an Ace."));
        }
        check("foundation accepts an Ace", foundation.playTo(aceClubs));
        try {
            foundation.playTo(new Card(2, 1));
            check("foundation checks suit before rank", false);
        } catch (IllegalPlayException e) {
            check("foundation checks suit before rank",
                    e.getMessage().equals("Plays to a foundation must match suit."));
        }
        try {
            foundation.playTo(threeClubs);
            check("foundation checks increasing rank", false);
        } catch (IllegalPlayException e) {
            check("foundation checks increasing rank",
                    e.getMessage().equals("Plays to a foundation must have the next increasing rank."));
        }
        check("foundation accepts next card", foundation.playTo(twoClubs));
        try {
            foundation.canPlayFrom();
            check("foundation cannot be played from", false);
        } catch (IllegalPlayException e) {
            check("foundation cannot be played from",
                    e.getMessage().equals("That card stack cannot be played from."));
        }
        try {
            foundation.playTo((Card) null);
            check("foundation rejects null", false);
        } catch (NullPointerException e) {
            check("foundation rejects null", true);
        }
    }

    private static void testCascade() throws IllegalPlayException {
        Card sevenDiamonds = new Card(6, 1);
        Cascade cascade = new Cascade();
        check("empty cascade accepts a card", cascade.playTo(sevenDiamonds));
        check("cascade accepts alternating color and lower rank", cascade.playTo(new Card(5, 3)));
        try {
            cascade.playTo(new Card(2, 0));
            check("cascade checks color before rank", false);
        } catch (IllegalPlayException e) {
            check("cascade checks color before rank",
                    e.getMessage().equals("Plays to a cascade must alternate in suit color."));
        }
        try {
            cascade.playTo(new Card(2, 1));
            check("cascade checks decreasing rank", false);
        } catch (IllegalPlayException e) {
            check("cascade checks decreasing rank",
                    e.getMessage().equals("Plays to a cascade must have the next decreasing rank."));
        }
        try {
            cascade.playTo((Card) null);
            check("cascade rejects null", false);
        } catch (NullPointerException e) {
            check("cascade rejects null", true);
        }
    }

    private static void testMoves() throws IllegalPlayException {
        Card aceClubs = new Card(0, 0);
        Card fiveSpades = new Card(4, 3);
        Card sixHearts = new Card(5, 2);
        Cascade source = new Cascade();
        source.addCard(fiveSpades);
        Cascade destination = new Cascade();
        destination.addCard(sixHearts);
        check("legal move between cascades", destination.playTo(source)
                && source.isEmpty() && destination.getTopCard() == fiveSpades);
        source.addCard(aceClubs);
        int sourceSize = source.size();
        int destinationSize = destination.size();
        try {
            destination.playTo(source);
            check("illegal move keeps both stacks unchanged", false);
        } catch (IllegalPlayException e) {
            check("illegal move keeps both stacks unchanged",
                    source.size() == sourceSize && destination.size() == destinationSize);
        }
    }

    private static void testDeck() throws IllegalPlayException {
        Card aceClubs = new Card(0, 0);
        Deck deck = new Deck(2);
        try {
            deck.canPlayFrom();
            check("deck cannot be played from", false);
        } catch (IllegalPlayException e) {
            check("deck cannot be played from",
                    e.getMessage().equals("That card stack cannot be played from."));
        }
        try {
            deck.playTo(aceClubs);
            check("deck cannot be played to", false);
        } catch (IllegalPlayException e) {
            check("deck cannot be played to",
                    e.getMessage().equals("Illegal stack number. Stacks are numbered 1-16."));
        }
        try {
            deck.playTo((Card) null);
            check("deck rejects null", false);
        } catch (NullPointerException e) {
            check("deck rejects null", true);
        }
    }

    private static void testGame() throws IllegalPlayException {
        FreecellGame game = new FreecellGame(2);
        int cardCount = 0;
        for (int i = 0; i <= 16; i++) {
            cardCount += game.getStack(i).length;
        }
        check("deal contains 52 cards", cardCount == 52);
        check("seed 2 has Ah on cascade 10",
                game.getStack(10)[6].toString().equals("Ah"));
        try {
            game.play(0, 1);
            check("stack 0 is out of range", false);
        } catch (IllegalPlayException e) {
            check("stack 0 is out of range",
                    e.getMessage().equals("Illegal stack number. Stacks are numbered 1-16."));
        }
        try {
            game.play(9, 17);
            check("stack 17 is out of range", false);
        } catch (IllegalPlayException e) {
            check("stack 17 is out of range",
                    e.getMessage().equals("Illegal stack number. Stacks are numbered 1-16."));
        }
        try {
            game.play(9, 9);
            check("source and destination must differ", false);
        } catch (IllegalPlayException e) {
            check("source and destination must differ",
                    e.getMessage().equals("Source and destination stacks must be different."));
        }
        try {
            game.play(1, 2);
            check("empty cell cannot be a source", false);
        } catch (IllegalPlayException e) {
            check("empty cell cannot be a source",
                    e.getMessage().equals("You cannot play from an empty stack."));
        }
        check("seed 2 move 10 to 5 succeeds", game.play(10, 5)
                && game.getStack(5)[0].toString().equals("Ah"));
        try {
            game.play(5, 1);
            check("foundation cannot be a source", false);
        } catch (IllegalPlayException e) {
            check("foundation cannot be a source",
                    e.getMessage().equals("That card stack cannot be played from."));
        }
        check("game board includes all sections",
                game.toString().contains("Cells:\n")
                && game.toString().contains("Foundations:\n")
                && game.toString().contains("Cascades:\n"));
    }

    public static void main(String[] args) throws IllegalPlayException {
        testCardStack();
        testCell();
        testFoundation();
        testCascade();
        testMoves();
        testDeck();
        testGame();
        System.out.println("RESULT: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
