public class Cascade extends CardStack {
	
	public Cascade() {
	
	}
	public boolean playTo(Card card) throws IllegalPlayException {
		if (card == null) {
			throw new NullPointerException();
		}
		if (!isEmpty()) {
			Card top = getTopCard();
			if (Card.suitIsRed[top.getSuit()] == Card.suitIsRed[card.getSuit()]) {
				throw new IllegalPlayException("Plays to a cascade must alternate in suit color.");
			}
			if (top.getRank() != card.getRank() + 1) {
				throw new IllegalPlayException("Plays to a cascade must have the next decreasing rank.");
			}
		}
		addCard(card);
		return true;
	}

}
