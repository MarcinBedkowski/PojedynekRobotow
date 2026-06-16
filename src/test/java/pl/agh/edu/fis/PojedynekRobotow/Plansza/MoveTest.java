package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoveTest {
	Move move1;

	@BeforeEach
	void setUp() {
		move1 = new Move(Field.of(1,2), Field.of(1,1));
	}

	@Test
	void testGetters() {
		Field end = move1.getEnd();
		Field start = move1.getStart();

		assertSame(Field.of(1,1), end);
		assertSame(Field.of(1,2), start);
	}

	@Test
	void testToString() {
		assertEquals("<1, 2>-><1, 1>", move1.toString());
	}

	@Test
	void testEquals() {
		Move move2 = new Move(Field.of(1,2), Field.of(1,1));
		Move move3 = new Move(Field.of(2,2), Field.of(1,1));

		assertNotEquals(null, move1);
		assertNotEquals(Field.of(1,1), move1);
		assertNotEquals(move3, move1);
		assertEquals(move2, move1);
	}
}