package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static org.junit.jupiter.api.Assertions.*;

class NodeTest {
	Node root;

	@BeforeEach
	void setUp() {
		root = new Node(new Board(), true);
		Node child;

		for(Move move : root.getBoardImage().getAllPossibleMoves(root.isSide1())){
			child = new Node(root.getBoardImage(), move, root.isSide1());
			root.getChildren().add(child);
			child.setParent(root);
		}
	}

	@Test
	void test() {

	}
}