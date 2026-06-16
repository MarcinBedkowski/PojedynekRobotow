package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static org.junit.jupiter.api.Assertions.*;

class RedRobotTest {
	RedRobot redRobot1;
	RedRobot redRobot2;

	@BeforeEach
	void setUp() {
		redRobot1 = RedRobot.get(0);
		redRobot2 = RedRobot.get(1);
	}

	@Test
	void testGetWithBadId() {
		assertThrows(RuntimeException.class, ()->{RedRobot redRobot = RedRobot.get(-1);});
		assertThrows(RuntimeException.class, ()->{RedRobot redRobot = RedRobot.get(3);});
	}

	@Test
	void testGetReturnsSameInstance() {
		RedRobot redRobot3 = RedRobot.get(0);
		RedRobot redRobot4 = RedRobot.get(1);

		assertSame(redRobot1, redRobot3);
		assertSame(redRobot2, redRobot4);
	}

	@Test
	void testGetSign() {
		assertEquals('R', redRobot1.getSign());
		assertEquals('R', redRobot2.getSign());
	}

	@Test
	void testGetId() {
		RedRobot redRobot3 = RedRobot.get(0);

		assertEquals(0, redRobot3.getId());
		assertEquals(0, redRobot1.getId());
		assertEquals(1, redRobot2.getId());
	}

	@Test
	void testCanMoveCorrect() {
		Move move1 = new Move(Field.of(3,3), Field.of(3,2));
		Move move2 = new Move(Field.of(3,3), Field.of(4,3));
		Move move3 = new Move(Field.of(3,3), Field.of(3,4));
		Move move4 = new Move(Field.of(3,3), Field.of(2,3));

		assertTrue(redRobot1.canMove(move1, true));
		assertTrue(redRobot1.canMove(move2, true));
		assertTrue(redRobot1.canMove(move3, true));
		assertTrue(redRobot1.canMove(move4, true));

		assertTrue(redRobot1.canMove(move1, false));
		assertTrue(redRobot1.canMove(move2, false));
		assertTrue(redRobot1.canMove(move3, false));
		assertTrue(redRobot1.canMove(move4, false));
	}

	@Test
	void testCanMoveToDistantFields() {
		Field startField = Field.of(3, 3);
		Field endField;
		int totalSide1 = 0;
		int totalSide2 = 0;

		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i, j);
				if (redRobot1.canMove(new Move(startField, endField), true))
					totalSide1++;
			}
		}

		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i, j);
				if (redRobot1.canMove(new Move(startField, endField), true))
					totalSide2++;
			}
		}

		assertEquals(4, totalSide1);
		assertEquals(4, totalSide2);
	}
}