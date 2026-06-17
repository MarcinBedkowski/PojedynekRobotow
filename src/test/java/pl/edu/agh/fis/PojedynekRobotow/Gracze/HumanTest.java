package pl.edu.agh.fis.PojedynekRobotow.Gracze;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Board;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Field;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HumanTest {
	@Disabled
	@Test
	void testGetMove1(){
		Board board = new Board();
		Player player = new Human(true);

		String input="1 1 1 2\n";
		System.setIn(new ByteArrayInputStream(input.getBytes()));
		Move move=player.getMove(board);

		Field field1=move.getStart();
		Field field2=move.getEnd();

		Field modelField1=Field.of(1,1);
		Field modelField2=Field.of(1,2);

		assertEquals(field1,modelField1);
		assertEquals(field2,modelField2);
	}

	@Disabled
	@Test
	void testGetMove2(){
		Board board = new Board();
		Player player = new Human(true);

		String input="Y 0 2 2\n";
		System.setIn(new ByteArrayInputStream(input.getBytes()));
		Move move=player.getMove(board);

		Field field1=move.getStart();
		Field field2=move.getEnd();

		Field modelField1=Field.of('Y',0);
		Field modelField2=Field.of(2,2);

		assertEquals(field1,modelField1);
		assertEquals(field2,modelField2);
	}

}