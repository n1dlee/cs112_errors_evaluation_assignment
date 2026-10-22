public class Foundation extends CardStack{
	
	public Foundation(){
		
	}
	public boolean canPlayFrom() throws IllegalPlayException {
		throw new IllegalPlayException("That card stack cannot be played from.");
	}
	public boolean playTo(Card card) throws IllegalPlayException {
		if (card == null) {
			throw new NullPointerException();
		}
		if (isEmpty()) {
			if (card.getRank() != 0) {
				throw new IllegalPlayException("The first foundation card must be an Ace.");
			}
		} else {
			Card top = getTopCard();
			if (card.getSuit() != top.getSuit()) {
				throw new IllegalPlayException("Plays to a foundation must match suit.");
			}
			if (card.getRank() != top.getRank() + 1) {
				throw new IllegalPlayException("Plays to a foundation must have the next increasing rank.");
			}
		}
		addCard(card);
		return true;
	}
}
