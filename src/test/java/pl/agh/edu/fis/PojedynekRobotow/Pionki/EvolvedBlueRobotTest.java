package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.ArrayList;
import java.util.List;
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

	@Test
	void testCanMove1 (){
		Piece piece = EvolvedBlueRobot.get(0);
		Field field = Field.of(1, 1);

		List<Move> legalMoves = new ArrayList<>();
		Move testMove;


		for(Field adjField : field.getAdjacentFields()){
			testMove = new Move(field, adjField);

			if(piece.canMove(testMove, true))
				legalMoves.add(testMove);
		}

		assertEquals(6, legalMoves.size());
	}

	void testCanMove2 (){
		Piece piece = EvolvedBlueRobot.get(0);
		Field field = Field.of(1, 1);
		Field testField1 = Field.of(0, 2);
		Field testField2 = Field.of(2, 2);
		Field testField3 = Field.of(0, 0);
		Field testField4 = Field.of(2, 0);

		Move testMove1 = new Move(field, testField1);
		Move testMove2 = new Move(field, testField2);
		Move testMove3 = new Move(field, testField3);
		Move testMove4 = new Move(field, testField4);

		assertEquals(false, piece.canMove(testMove3, true) || piece.canMove(testMove4, true));
		assertEquals(false, piece.canMove(testMove1, false) || piece.canMove(testMove2, false));

	}
}