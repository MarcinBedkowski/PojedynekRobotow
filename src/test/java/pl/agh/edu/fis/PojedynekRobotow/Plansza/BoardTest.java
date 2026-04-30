package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

	@Test
	void testToString() {
		Board board = new Board();
		String modelAnswer = "Zbite piony: \n" +
				"\t0\t1\t2\n" +
				"0\tT\tT\tT\t\n" +
				"1\t_\tT\t_\t\n" +
				"2\t_\tT\t_\t\n" +
				"3\tT\tT\tT\t\n" +
				"Zbite piony: \n";

		assertEquals(modelAnswer, board.toString());
	}
}