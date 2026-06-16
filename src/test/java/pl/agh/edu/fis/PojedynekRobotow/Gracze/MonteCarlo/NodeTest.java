package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

class NodeTest {
	Node root;

	@BeforeEach
	void setUp() {
		root = new Node(new Board(), true);
		Node child;

		for (Move move : root.getBoardImage().getAllPossibleMoves(root.isSide1())) {
			child = new Node(root.getBoardImage(), move, root.isSide1());
			root.getChildren().add(child);
			child.setParent(root);
		}
	}

	@Test
	void testGetChildrenRightSize() {
		assertEquals(4, root.getChildren().size());
	}

	@Test
	void testGetBoardImage() {
		Board board4 = new Board();

		assertEquals(board4.toString(), root.getBoardImage().toString());
	}

	@Test
	void testIncrementVisitCount() {
		root.incrementVisitCount();
		assertEquals(1, root.getVisitCount());
	}

	@Test
	void testIncrementWinCount() {
		root.incrementWinCount();
		assertEquals(1, root.getWinCount());
	}

	@Test
	void testGetRoot() {
		for(Node child : root.getChildren())
			assertSame(root, child.getParent());
	}

	@Test
	void testGetLastMove() {

		Set<Move> expectedMovesSet=  new TreeSet<>(Move.getComparator());
		expectedMovesSet.addAll(Arrays.asList(
				new Move(Field.of(1,2), Field.of(1,1)),
				new Move(Field.of(1,3), Field.of(0,2)),
				new Move(Field.of(1,3), Field.of(2,2)),
				new Move(Field.of(2,3), Field.of(2,2))
		));
		Set<Move> resultMovesSet = new TreeSet<>(Move.getComparator());
		for(Node child : root.getChildren()){
			resultMovesSet.add(child.getLastMove());
		}

		assertEquals(expectedMovesSet, resultMovesSet);
	}

	@Test
	void testIsSide1(){
		for(Node child : root.getChildren()){
			assertFalse(child.isSide1());
		}
	}

	@Test
	void testGetRandomChild(){
//		Node node;
		for(int i = 0; i < 100; i++){
			assertTrue(root.getChildren().contains(root.getRandomChild()));
		}
	}

	@Test
	void testFindBestNodeWithUCTChoosesDifferentChildrenWin(){


		Node prevNode = root.findBestNodeWithUCT();
		Node nextNode;
		prevNode.incrementVisitCount();
		root.incrementVisitCount();
		root.incrementWinCount();

		for(Node child : root.getChildren()){
			nextNode=root.findBestNodeWithUCT();
			assertNotSame(prevNode,nextNode);
			nextNode.incrementVisitCount();
			root.incrementVisitCount();
			root.incrementWinCount();
			prevNode=nextNode;
		}
	}

	@Test
	void testFindBestNodeWithUCTChoosesDifferentChildrenLose() {


		Node prevNode = root.findBestNodeWithUCT();
		Node nextNode;
		prevNode.incrementVisitCount();
		prevNode.incrementWinCount();
		root.incrementVisitCount();

		for (Node child : root.getChildren()) {
			nextNode = root.findBestNodeWithUCT();
			assertNotSame(prevNode, nextNode);
			nextNode.incrementVisitCount();
			nextNode.incrementWinCount();
			root.incrementVisitCount();
			prevNode = nextNode;
		}
	}
}