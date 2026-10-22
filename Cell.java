public class Cell extends CardStack {
	public Cell() {
		
	}
	
	public boolean playTo(Card card) throws IllegalPlayException {
		if (card == null) {
			throw new NullPointerException();
		}
		if (!isEmpty()) {
			throw new IllegalPlayException("Cells may only contain a single card.");
		}
		addCard(card);
		return true;
	}
}
