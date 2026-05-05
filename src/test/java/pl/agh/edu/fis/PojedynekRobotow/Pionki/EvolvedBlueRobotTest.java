package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.Test;

import java.util.TreeMap;

import static org.junit.jupiter.api.Assertions.*;

class EvolvedBlueRobotTest {
	@Test
	void testEquals() {
		Piece piece1 = EvolvedBlueRobot.get(0);
		Piece piece2 = EvolvedBlueRobot.get(0);

		TreeMap<Integer, Piece> testMap = new TreeMap<>();

		testMap.put(Integer.valueOf(1), piece1);

		assertEquals(piece1, testMap.get(Integer.valueOf(1)));
		assertEquals(piece2, piece1);
		assertSame(piece2, piece1);
	}
}