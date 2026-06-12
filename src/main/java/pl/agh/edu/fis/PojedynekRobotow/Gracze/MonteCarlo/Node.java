package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Node implements Comparable<Node> {
	private List<Node> children;
	private Node parent;
	private Board boardImage;
	private Move lastMove;
	private int winCount;
	private int visitCount;
	private final boolean side1; //A zatem side1 oznacza gracza, który BĘDZIE wykonywał ruch

	public Node(Board board, boolean side1){
		this.boardImage = new Board(board);
		this.lastMove = null;
		this.side1 = side1;
		this.children = new ArrayList<>();

		this.visitCount = 0;
		this.winCount = 0;
		parent = null;
	}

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

	public List<Node> getChildren() {
		return children;
	}

	public Node getParent() {
		return parent;
	}

	public void setParent(Node parent) {
		this.parent = parent;
	}

	public Board getBoardImage() {
		return boardImage;
	}

	public boolean isSide1() {
		return side1;
	}

	public void incrementWinCount() {winCount++;}

	public void incrementVisitCount() {visitCount++;}

	public Move getLastMove() {
		return lastMove;
	}

	public int getVisitCount() {
		return visitCount;
	}

	public int getWinCount() {
		return winCount;
	}

	public Node getRandomChild(){
		Random gen = new Random();
		int index = gen.nextInt(children.size());
		Node child = children.get(index);

		return child;
	}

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
