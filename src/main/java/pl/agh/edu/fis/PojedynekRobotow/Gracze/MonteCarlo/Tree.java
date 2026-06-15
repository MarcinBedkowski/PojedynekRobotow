package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;

/**
 * Represents a Monte Carlo search tree. The tree contains the root node from which the search begins.
 */
public class Tree {
	private final Node root;

	/**
	 * Creates a new search tree for the given board state and side.
	 * @param board current board state
	 * @param side1 side that is about to make a move
	 */
	public Tree(Board board, boolean side1){
		root = new Node(board, side1);
	}

	/**
	 * Returns the root node of the search tree.
	 * @return root node
	 */
	public Node getRoot() {
		return root;
	}
}
