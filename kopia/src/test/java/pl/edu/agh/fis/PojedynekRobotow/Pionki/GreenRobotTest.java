package pl.edu.agh.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Field;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import static org.junit.jupiter.api.Assertions.*;

class GreenRobotTest {
	GreenRobot greenRobot1;
	GreenRobot greenRobot2;

	@BeforeEach
	void setUp() {
		greenRobot1 = GreenRobot.get(0);
		greenRobot2 = GreenRobot.get(1);
	}

	@Test
	void testGetWithBadId() {
		assertThrows(RuntimeException.class, ()->{GreenRobot greenRobot = GreenRobot.get(-1);});
		assertThrows(RuntimeException.class, ()->{GreenRobot greenRobot = GreenRobot.get(3);});
	}

	@Test
	void testGetReturnsSameInstance() {
		GreenRobot greenRobot3 = GreenRobot.get(0);
		GreenRobot greenRobot4 = GreenRobot.get(1);

		assertSame(greenRobot1, greenRobot3);
		assertSame(greenRobot2, greenRobot4);
	}

	@Test
	void testGetSign() {
		assertEquals('G', greenRobot1.getSign());
		assertEquals('G', greenRobot1.getSign());
	}

	@Test
	void testGetId() {
		GreenRobot greenRobot3 = GreenRobot.get(0);

		assertEquals(0, greenRobot3.getId());
		assertEquals(0, greenRobot1.getId());
		assertEquals(1, greenRobot2.getId());
	}

	@Test
	void testCanMoveCorrect() {
		Move move1 = new Move(Field.of(3,3), Field.of(4,2));
		Move move2 = new Move(Field.of(3,3), Field.of(4,4));
		Move move3 = new Move(Field.of(3,3), Field.of(2,4));
		Move move4 = new Move(Field.of(3,3), Field.of(2,2));

		assertTrue(greenRobot1.canMove(move1, true));
		assertTrue(greenRobot1.canMove(move2, true));
		assertTrue(greenRobot1.canMove(move3, true));
		assertTrue(greenRobot1.canMove(move4, true));

		assertTrue(greenRobot1.canMove(move1, false));
		assertTrue(greenRobot1.canMove(move2, false));
		assertTrue(greenRobot1.canMove(move3, false));
		assertTrue(greenRobot1.canMove(move4, false));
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
				if (greenRobot1.canMove(new Move(startField, endField), true))
					totalSide1++;
			}
		}

		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i, j);
				if (greenRobot1.canMove(new Move(startField, endField), true))
					totalSide2++;
			}
		}

		assertEquals(4, totalSide1);
		assertEquals(4, totalSide2);
	}
}