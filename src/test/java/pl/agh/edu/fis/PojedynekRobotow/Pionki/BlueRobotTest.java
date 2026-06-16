package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class BlueRobotTest {
	BlueRobot blueRobot1;
	BlueRobot blueRobot2;

	@BeforeEach
	void setUp() {
		blueRobot1 = BlueRobot.get(0);
		blueRobot2 = BlueRobot.get(1);
	}

	@Test
	void testGetWithBadId() {
		assertThrows(RuntimeException.class, ()->{BlueRobot blueRobot3 = BlueRobot.get(3);});
		assertThrows(RuntimeException.class, ()->{BlueRobot blueRobot3 = BlueRobot.get(-1);});
	}

	@Test
	void testGetReturnsSameInstance() {
		BlueRobot blueRobot3 = BlueRobot.get(0);
		BlueRobot blueRobot4 = BlueRobot.get(1);

		assertSame(blueRobot3, blueRobot1);
		assertSame(blueRobot4, blueRobot2);
	}

	@Test
	void testGetSign() {
		assertEquals('B', blueRobot1.getSign());
		assertEquals('B', blueRobot2.getSign());
	}

	@Test
	void testGetId() {
		BlueRobot blueRobot3 = BlueRobot.get(0);

		assertEquals(0, blueRobot3.getId());
		assertEquals(0, blueRobot1.getId());
		assertEquals(1, blueRobot2.getId());
	}

	@Test
	void testCanMoveCorrect() {
		Move goodMove1 = new Move(Field.of(0,0), Field.of(0,1));
		Move goodMove2 = new Move(Field.of(0,1), Field.of(0,0));

		assertTrue(blueRobot1.canMove(goodMove1, false));
		assertTrue(blueRobot1.canMove(goodMove2, true));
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
				if (blueRobot1.canMove(new Move(startField, endField), true))
					totalSide1++;
			}
		}

		for(int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				endField = Field.of(i,j);
				if (blueRobot1.canMove(new Move(startField, endField), true))
					totalSide2++;
			}
		}

		assertEquals(1, totalSide1);
		assertEquals(1, totalSide2);
	}
}