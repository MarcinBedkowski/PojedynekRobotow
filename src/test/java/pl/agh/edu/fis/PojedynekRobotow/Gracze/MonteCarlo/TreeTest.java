package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;

import static org.junit.jupiter.api.Assertions.*;

class TreeTest {
	Tree tree;

	@BeforeEach
	void setUp(){
		tree=new Tree(new Board(),true);
	}

	@Test
	void testGetRoot(){
		Board board = new Board();
		assertEquals(board.toString(),tree.getRoot().getBoardImage().toString());
	}
}