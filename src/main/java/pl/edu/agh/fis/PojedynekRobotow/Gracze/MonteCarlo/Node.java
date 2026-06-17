package pl.edu.agh.fis.PojedynekRobotow.Gracze.MonteCarlo;

import pl.edu.agh.fis.PojedynekRobotow.Plansza.Board;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Represents a node in the Monte Carlo Tree Search.
 */
public class Node implements Comparable<Node> {
	private List<Node> children;
	private Node parent;
	private Board boardImage;
	private Move lastMove;
	private int winCount;
	private int visitCount;
	private final boolean side1;

	/**
	 * Creates a root node for the search tree.
	 * @param board current board state
	 * @param side1 side that is about to move
	 */
	public Node(Board board, boolean side1){
		this.boardImage = new Board(board);
		this.lastMove = null;
		this.side1 = side1;
		this.children = new ArrayList<>();

		this.visitCount = 0;
		this.winCount = 0;
		parent = null;
	}

	/**
	 * Creates a child node by applying the given move to the board state.
	 * @param board parent board state
	 * @param move move leading to this node
	 * @param prevSide1 side that performed the move
	 */
	public Node(Board board, Move move, boolean prevSide1) {
		this.boardImage = new Board(board);
		this.lastMove = move;
		this.side1 = !prevSide1;
		this.children = new ArrayList<>();
		boardImage.performMove(this.lastMove, prevSide1);

		visitCount = 0;
		winCount = 0;
		parent = null;
	}

	public Node findBestNodeWithUCT(){
		return Collections.max(getChildren());
	}

	/**
	 * Returns the list of child nodes.
	 * @return list of children
	 */
	public List<Node> getChildren() {
		return children;
	}

	/**
	 * Returns the parent node.
	 * @return parent node
	 */
	public Node getParent() {
		return parent;
	}

	/**
	 * Sets the parent node.
	 * @param parent parent node to set
	 */
	public void setParent(Node parent) {
		this.parent = parent;
	}

	/**
	 * Returns the board state stored in this node.
	 * @return board state
	 */
	public Board getBoardImage() {
		return boardImage;
	}


	/**
	 * Returns the side that is about to move.
	 * @return true for side 1, false otherwise
	 */
	public boolean isSide1() {
		return side1;
	}

	/**
	 * Increments the win counter of this node.
	 */
	public void incrementWinCount() {winCount++;}

	/**
	 * Increments the visit counter of this node.
	 */
	public void incrementVisitCount() {visitCount++;}

	/**
	 * Returns the move that led to this node.
	 * @return last move
	 */
	public Move getLastMove() {
		return lastMove;
	}

	/**
	 * Returns the number of visits of this node.
	 * @return visit count
	 */
	public int getVisitCount() {
		return visitCount;
	}

	/**
	 * Returns the number of wins of this node.
	 * @return win count
	 */
	public int getWinCount() {
		return winCount;
	}

	/**
	 * Returns a random child node.
	 * @return randomly selected child node
	 */
	public Node getRandomChild(){
		Random gen = new Random();
		int index = gen.nextInt(children.size());
		Node child = children.get(index);

		return child;
	}

	/**
	 * Compares this node with another node using the UCT value.
	 * @param node node to compare with
	 * @return comparison result based on UCT values
	 */
	@Override
	public int compareTo(Node node){
		double myValue = UCT.uctValue(this.parent.visitCount, this.winCount, this.visitCount);
		double theirValue = UCT.uctValue(node.parent.visitCount, node.winCount, node.visitCount);

		return Double.compare(myValue, theirValue);
	}

	@Override
	public String toString(){
		StringBuilder out = new StringBuilder();
		out.append("VC=");
		out.append(visitCount);
		out.append("\nWC=");
		out.append(winCount);
		out.append("\nUCT=");
		out.append(UCT.uctValue(visitCount, winCount, visitCount));
		out.append('\n');
		out.append(boardImage.toString());
		out.append('\n');
		for(Node child : children){
			out.append(child.lastMove);
			out.append('\n');
			out.append("VC=");
			out.append(child.visitCount);
			out.append("\nWC=");
			out.append(child.winCount);
			out.append("\nUCT=");
			out.append(UCT.uctValue(visitCount, child.winCount, child.visitCount));
			out.append("\n");
		}

		return out.toString();
	}
}
