package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;


public class Tree {
	private final Node root;

	public Tree(Board board, boolean side1){
		root = new Node(board, side1);
	}

	public Node getRoot() {
		return root;
	}
}
