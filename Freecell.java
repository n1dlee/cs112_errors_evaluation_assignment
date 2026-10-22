import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Freecell {
	public Freecell() {
	}

	public void play() {
		play(new Random().nextLong());
	}

	public void play(long seed) {
		FreecellGame game = new FreecellGame(seed);
		Scanner in = new Scanner(System.in);

		while (true) {
			System.out.println(game);
			if (game.isGameOver()) {
				System.out.println("You win!");
				return;
			}
			System.out.print("Please enter source and destination card stacks, or \"-1\" to quit: ");
			try {
				if (!in.hasNext()) {
					return;
				}
				int source = in.nextInt();
				if (source == -1) {
					return;
				}
				if (!in.hasNext()) {
					return;
				}
				int destination = in.nextInt();
				game.play(source, destination);
			} catch (InputMismatchException e) {
				System.out.println("Source and destination card stacks must be entered as integers (1-16).");
				in.nextLine();
			} catch (IllegalPlayException e) {
				System.out.println("Illegal play: " + e.getMessage());
			}
		}
	}

	public static void main(String[] args) {
		new Freecell().play(0);
	}
}
