package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

	@Test
	void testToString() {
		Board board = new Board();
		String modelAnswer = "Zbite piony: \n" +
				"\t0\t1\t2\n" +
				"0\tr\ty\tg\t\n" +
				"1\t_\tb\t_\t\n" +
				"2\t_\tB\t_\t\n" +
				"3\tG\tY\tR\t\n" +
				"Zbite piony: \n";

		assertEquals(modelAnswer, board.toString());
	}

	@Test
	void testPerformMove1() {
		Board board = new Board();

		Move move1 = new Move(Field.of(1, 3),Field.of(1, 2));
		Move move2 = new Move(Field.of(1, 3), Field.of('T', 0));
		Move move3 = new Move(Field.of(4, 4), Field.of(1, 1));
		Move move4 = new Move(Field.of(1, 3), Field.of(4, 4));
		Move move5 = new Move(Field.of(1, 1), Field.of(1, 2));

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

		Move move1 = new Move(Field.of(1,2), Field.of(1,1));
		Move move2 = new Move(Field.of(1,3), Field.of('T', 0));
		Move move3 = new Move(Field.of(4,4), Field.of(1,1));
		Move move4 = new Move(Field.of(1,3), Field.of(4,4));
		Move move5 = new Move(Field.of(1,1), Field.of(1,2));

		assertDoesNotThrow(()->board.performMove(move1, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move2, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move3, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move4, true));
		assertThrows(RuntimeException.class, ()->board.performMove(move5, true));
	}

	@Test
	void testGetAllPossibleMovesInitial(){
		Board board = new Board();

		Comparator<Move> comparator = (a,b)->{
			if(a.getStart() == b.getStart() && a.getEnd() == b.getEnd()) {
				return 0;
			} else if (a.getStart() == b.getStart()){
				return a.getEnd().compareTo(b.getEnd());
			} else {
				return a.getStart().compareTo(b.getStart());
			}
		};

		Set<Move> movesBeforeMove = new TreeSet<>(comparator);
		movesBeforeMove.addAll(Arrays.asList( new Move(Field.of(1,2), Field.of(1,1)),
				new Move(Field.of(1,3), Field.of(0,2)),
				new Move(Field.of(1,3), Field.of(2,2)),
				new Move(Field.of(2,3), Field.of(2,2))));

		Set<Move> resultMoves = new TreeSet<>(comparator);
		resultMoves.addAll(board.getAllPossibleMoves(true));

		assertEquals(movesBeforeMove, resultMoves);
	}

	@Test
	void testGetAllPossibleMovesAfterOneMove(){
		Board board = new Board();
		board.performMove(new Move(Field.of(1,2), Field.of(1,1)), true);

		Comparator<Move> comparator = (a,b)->{
			if(a.getStart() == b.getStart() && a.getEnd() == b.getEnd()) {
				return 0;
			} else if (a.getStart() == b.getStart()){
				return a.getEnd().compareTo(b.getEnd());
			} else {
				return a.getStart().compareTo(b.getStart());
			}
		};

		Set<Move> movesBeforeMove = new TreeSet<>(comparator);
		movesBeforeMove.addAll(Arrays.asList( new Move(Field.of(1,1), Field.of(1,0)),
				new Move(Field.of(1,3), Field.of(0,2)),
				new Move(Field.of(1,3), Field.of(2,2)),
				new Move(Field.of(1,3), Field.of(1,2)),
				new Move(Field.of(0,3), Field.of(1,2)),
				new Move(Field.of('B',0), Field.of(0,1)),
				new Move(Field.of('B',0), Field.of(2,1)),
				new Move(Field.of('B',0), Field.of(0,2)),
				new Move(Field.of('B',0), Field.of(1,2)),
				new Move(Field.of('B',0), Field.of(2,2)),
				new Move(Field.of(2,3), Field.of(2,2))));

		Set<Move> resultMoves = new TreeSet<>(comparator);
		resultMoves.addAll(board.getAllPossibleMoves(true));

		assertEquals(movesBeforeMove, resultMoves);
	}

	@Test
	void testCheckMove(){
		Board board = new Board();
		Move move = new Move(Field.of(0,3), Field.of(-1, 4));
		assertFalse(board.checkMove(move, true));
	}

	@Test
	void testCopyConstructor(){
		Board board = new Board();
		Board copyBoard = new Board(board);

		assertEquals(copyBoard.toString(), board.toString());

		board.performMove(new Move(Field.of(1,2), Field.of(1,1)), true);

		assertNotEquals(copyBoard.toString(), board.toString());
	}

	@Test
	void testPerformWinningMoveSide1() {
		Board board = new Board(new char[][]{
				{'_', '_', '_'},
				{'_', 'Y', '_'},
				{'_', '_', '_'},
				{'_', '_', '_'}
		});

		board.performMove(new Move(Field.of(1,1), Field.of(1,0)), true);
		assertEquals(BoardStatus.SIDE1, board.getStatus());
	}

	@Test
	void testPerformWinningMoveSide2() {
		Board board = new Board(new char[][]{
				{'_', '_', '_'},
				{'_', '_', '_'},
				{'_', 'y', '_'},
				{'_', '_', '_'}
		});

		board.performMove(new Move(Field.of(1,2), Field.of(1,3)), false);
		assertEquals(BoardStatus.SIDE2, board.getStatus());
	}

	@Test
	void testKillingYellowSide1() {
		Board board = new Board(new char[][]{
				{'_', 'y', '_'},
				{'_', 'B', '_'},
				{'_', '_', '_'},
				{'_', '_', '_'}
		});

		board.performMove(new Move(Field.of(1,1), Field.of(1,0)), true);
		assertEquals(BoardStatus.SIDE1, board.getStatus());
	}

	@Test
	void testKillingYellowSide2() {
		Board board = new Board(new char[][]{
				{'_', 'b', '_'},
				{'_', 'Y', '_'},
				{'_', '_', '_'},
				{'_', '_', '_'}
		});

		board.performMove(new Move(Field.of(1,0), Field.of(1,1)), false);
		assertEquals(BoardStatus.SIDE2, board.getStatus());
	}

//	impossible to pass(right now)

//	@Test
//	void testCreateFromArray() {
//		Board board = Board.createBoardFromArray(new char[][]{
//				{'r', 'y', 'g'},
//				{'_', 'b', '_'},
//				{'_', 'B', '_'},
//				{'G', 'Y', 'R'}
//		});
//		Board expectedBoard=new Board();
//		assertEquals(expectedBoard.toString(),board.toString());
//	}
}