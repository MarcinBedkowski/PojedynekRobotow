package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static org.junit.jupiter.api.Assertions.*;

class YellowRobotTest {
	YellowRobot yellowRobot1;
	YellowRobot yellowRobot2;

	@BeforeEach
	void setUp() {
		yellowRobot1 = YellowRobot.get(0);
		yellowRobot2 = YellowRobot.get(1);
	}

	@Test
	void testGetWithBadId() {
		assertThrows(RuntimeException.class, ()->{YellowRobot yellowRobot = YellowRobot.get(-1);});
		assertThrows(RuntimeException.class, ()->{YellowRobot yellowRobot = YellowRobot.get(3);});
	}

	@Test
	void testGetReturnsSameInstance() {
		YellowRobot yellowRobot3 = YellowRobot.get(0);
		YellowRobot yellowRobot4 = YellowRobot.get(1);

		assertSame(yellowRobot1, yellowRobot3);
		assertSame(yellowRobot2, yellowRobot4);
	}

	@Test
	void testGetSign() {
		assertEquals('Y', yellowRobot1.getSign());
		assertEquals('Y', yellowRobot2.getSign());
	}

	@Test
	void testGetId() {
		YellowRobot yellowRobot3 = YellowRobot.get(0);

		assertEquals(0, yellowRobot3.getId());
		assertEquals(0, yellowRobot1.getId());
		assertEquals(1, yellowRobot2.getId());
	}

	@Test
	void testCanMoveCorrect() {
		Move move1 = new Move(Field.of(3,3), Field.of(3,2));
		Move move2 = new Move(Field.of(3,3), Field.of(4,2));
		Move move3 = new Move(Field.of(3,3), Field.of(4,3));
		Move move4 = new Move(Field.of(3,3), Field.of(4,4));
		Move move5 = new Move(Field.of(3,3), Field.of(3,4));
		Move move6 = new Move(Field.of(3,3), Field.of(2,4));
		Move move7 = new Move(Field.of(3,3), Field.of(2,3));
		Move move8 = new Move(Field.of(3,3), Field.of(2,2));

		assertTrue(yellowRobot1.canMove(move1, true));
		assertTrue(yellowRobot1.canMove(move2, true));
		assertTrue(yellowRobot1.canMove(move3, true));
		assertTrue(yellowRobot1.canMove(move4, true));
		assertTrue(yellowRobot1.canMove(move5, true));
		assertTrue(yellowRobot1.canMove(move6, true));
		assertTrue(yellowRobot1.canMove(move7, true));
		assertTrue(yellowRobot1.canMove(move8, true));


		assertTrue(yellowRobot1.canMove(move1, false));
		assertTrue(yellowRobot1.canMove(move2, false));
		assertTrue(yellowRobot1.canMove(move3, false));
		assertTrue(yellowRobot1.canMove(move4, false));
		assertTrue(yellowRobot1.canMove(move5, false));
		assertTrue(yellowRobot1.canMove(move6, false));
		assertTrue(yellowRobot1.canMove(move7, false));
		assertTrue(yellowRobot1.canMove(move8, false));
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
				if (yellowRobot1.canMove(new Move(startField, endField), true))
					totalSide1++;
			}
		}

		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i, j);
				if (yellowRobot1.canMove(new Move(startField, endField), true))
					totalSide2++;
			}
		}

		assertEquals(8, totalSide1);
		assertEquals(8, totalSide2);
	}
}