package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

	@Test
	void testToString() {
		Board board = new Board();
		String modelAnswer = "Zbite piony: \n" +
				"\t0\t1\t2\n" +
				"0\tR\tY\tG\t\n" +
				"1\t_\tB\t_\t\n" +
				"2\t_\tB\t_\t\n" +
				"3\tG\tY\tR\t\n" +
				"Zbite piony: \n";

		assertEquals(modelAnswer, board.toString());
	}

	@Test
	void testPerformMove1() {
		Board board = new Board();

		Move move1 = new Move(BoardField.of(1, 3), BoardField.of(1, 2));
		Move move2 = new Move(BoardField.of(1, 3), KilledField.of('T', 0));
		Move move3 = new Move(BoardField.of(4, 4), BoardField.of(1, 1));
		Move move4 = new Move(BoardField.of(1, 3), BoardField.of(4, 4));
		Move move5 = new Move(BoardField.of(1, 1), BoardField.of(1, 2));

		assertThrows(RuntimeException.class, () -> board.performMove(move1, true));
		assertThrows(RuntimeException.class, () -> board.performMove(move2, true));
		assertThrows(RuntimeException.class, () -> board.performMove(move3, true));
		assertThrows(RuntimeException.class, () -> board.performMove(move4, true));
		assertThrows(RuntimeException.class, () -> board.performMove(move5, true));
	}

	@Test
	//Przetestować po napisaniu pionków.
	void testPerformMove2() {
		Board board = new Board();

		Move move1 = new Move(BoardField.of(1,2), BoardField.of(1,1));
		Move move2 = new Move(BoardField.of(1,3), KilledField.of('T', 0));
		Move move3 = new Move(BoardField.of(4,4), BoardField.of(1,1));
		Move move4 = new Move(BoardField.of(1,3), BoardField.of(4,4));
		Move move5 = new Move(BoardField.of(1,1), BoardField.of(1,2));

		assertDoesNotThrow(()->board.performMove(move1, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move2, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move3, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move4, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move5, true));
	}

	@Test
	void testGetAllPossibleMoves(){
		Board board = new Board();

		assertEquals("[<1, 2>-><1, 1>, <1, 3>-><0, 2>, <1, 3>-><2, 2>, <2, 3>-><2, 2>]", board.getAllPossibleMoves(true).toString());
		board.performMove(new Move(BoardField.of(1,2), BoardField.of(1,1)), true);
		assertEquals("[<B, 0>-><0, 1>, <B, 0>-><0, 2>, <B, 0>-><1, 2>, <B, 0>-><2, 1>, <B, 0>-><2, 2>, <0, 3>-><1, 2>, <1, 1>-><1, 0>, <1, 3>-><0, 2>, <1, 3>-><1, 2>, <1, 3>-><2, 2>, <2, 3>-><2, 2>]", board.getAllPossibleMoves(true).toString());
	}

	@Test
	void testCopyConstructor(){
		Board board = new Board();
		Board copyBoard = new Board(board);


		assertEquals(copyBoard.toString(), board.toString());

		board.performMove(new Move(BoardField.of(1,2), BoardField.of(1,1)), true);

		assertNotEquals(copyBoard.toString(), board.toString());
	}
}