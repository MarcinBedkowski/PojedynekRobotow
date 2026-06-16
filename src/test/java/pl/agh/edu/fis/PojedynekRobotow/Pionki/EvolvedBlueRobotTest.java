package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

class EvolvedBlueRobotTest {
	EvolvedBlueRobot evolvedBlueRobot1;
	EvolvedBlueRobot evolvedBlueRobot2;

	@BeforeEach
	void setUp() {
		evolvedBlueRobot1 = EvolvedBlueRobot.get(0);
		evolvedBlueRobot2 = EvolvedBlueRobot.get(1);
	}

	@Test
	void testGetWithBadId() {
		assertThrows(RuntimeException.class, ()->{EvolvedBlueRobot evolvedBlueRobot = EvolvedBlueRobot.get(-1);});
		assertThrows(RuntimeException.class, ()->{EvolvedBlueRobot evolvedBlueRobot = EvolvedBlueRobot.get(3);});
	}

	@Test
	void testGetReturnsSameInstance() {
		EvolvedBlueRobot evolvedBlueRobot3 = EvolvedBlueRobot.get(0);
		EvolvedBlueRobot evolvedBlueRobot4 = EvolvedBlueRobot.get(1);

		assertSame(evolvedBlueRobot1, evolvedBlueRobot3);
		assertSame(evolvedBlueRobot2, evolvedBlueRobot4);
	}

	@Test
	void testGetSign() {
		assertEquals('E', evolvedBlueRobot1.getSign());
		assertEquals('E', evolvedBlueRobot2.getSign());
	}

	@Test
	void testGetId() {
		EvolvedBlueRobot evolvedBlueRobot3 = EvolvedBlueRobot.get(0);

		assertEquals(0, evolvedBlueRobot3.getId());
		assertEquals(0, evolvedBlueRobot1.getId());
		assertEquals(1, evolvedBlueRobot2.getId());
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

		assertTrue(evolvedBlueRobot1.canMove(move1, true));
		assertTrue(evolvedBlueRobot1.canMove(move2, true));
		assertTrue(evolvedBlueRobot1.canMove(move3, true));
		assertTrue(evolvedBlueRobot1.canMove(move5, true));
		assertTrue(evolvedBlueRobot1.canMove(move7, true));
		assertTrue(evolvedBlueRobot1.canMove(move8, true));

		assertTrue(evolvedBlueRobot1.canMove(move1, false));
		assertTrue(evolvedBlueRobot1.canMove(move3, false));
		assertTrue(evolvedBlueRobot1.canMove(move4, false));
		assertTrue(evolvedBlueRobot1.canMove(move5, false));
		assertTrue(evolvedBlueRobot1.canMove(move6, false));
		assertTrue(evolvedBlueRobot1.canMove(move7, false));
	}

	@Test
	void testCanMoveToDistantFields() {
		Field startField = Field.of(3,3);
		Field endField;
		int totalSide1 = 0;
		int totalSide2 = 0;

		for(int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i,j);
				if (evolvedBlueRobot1.canMove(new Move(startField, endField), true)) {
					totalSide1++;
				}
			}
		}

		for(int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i,j);
				if (evolvedBlueRobot1.canMove(new Move(startField, endField), false)) {
					totalSide2++;
				}
			}
		}

		assertEquals(6, totalSide1);
		assertEquals(6, totalSide2);
	}
}