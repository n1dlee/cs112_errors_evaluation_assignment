import java.util.Stack;

public class CardStack {
	
	protected Stack<Card> stack;
	
	public CardStack() {
        this.stack = new Stack<Card>();
    }
	
	public void addCard(Card card) {
		// Add the given card to the top of the stack.
		
		if (card != null) {
            stack.push(card);
        }
	}
	
	public boolean canPlayFrom() throws IllegalPlayException {
		if (isEmpty()) {
			throw new IllegalPlayException("You cannot play from an empty stack.");
		}
		return true;
	}
	
	public Card getTopCard() {
		return stack.peek();
	}
	
	public boolean isEmpty() {
		// Return whether or not the card stack is empty.

		return stack.isEmpty();
	}
	
	public boolean playTo(Card card) throws IllegalPlayException {
        if (card == null) {
            throw new NullPointerException();
        }
        addCard(card);
        return true;
    }
	
	public boolean playTo(CardStack otherStack) throws IllegalPlayException {
		if (otherStack == null) {
			throw new NullPointerException();
		}
		otherStack.canPlayFrom();
		Card topCard = otherStack.getTopCard();
		playTo(topCard);
		otherStack.removeTopCard();
		return true;
	}
	
	public Card removeTopCard() {
		return stack.pop();
	}
	
	public int size() {
		return stack.size();
	}
	
	public Card[] toArray() {
		// Return an array of Card objects in this stack, ordered bottom to top.

		return stack.toArray(new Card[0]);
	}
	
	@Override
	public String toString() {
		
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < stack.size(); i++) {
			if(i > 0) {
				sb.append(", ");
			}
			sb.append(stack.get(i).toString());
		}
		
		return sb.toString(); 
	}
	
	
	
}
