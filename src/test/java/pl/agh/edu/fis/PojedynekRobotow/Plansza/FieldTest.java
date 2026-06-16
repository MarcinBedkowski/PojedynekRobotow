package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import com.sun.security.jgss.GSSUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;

import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FieldTest {
    Field fieldFromBoard;
    Field fieldOfPiece;

    @BeforeEach
    void setUp() {
        fieldFromBoard = Field.of(3,3);
        fieldOfPiece = Field.of('B',0);
    }

    @Test
    void testOfCreatesCorrectField() {
        assertEquals(3, fieldFromBoard.getX());
        assertEquals(3, fieldFromBoard.getY());

        assertEquals('B', fieldOfPiece.getX());
        assertEquals(0, fieldOfPiece.getY());
    }

    void testOfDoesNotCreateDuplicates() {
        Field field1 = Field.of(3,3);
        Field field2 = Field.of('B', 0);

        assertSame(fieldFromBoard, field1);
        assertSame(fieldOfPiece, field2);
    }

    @Test
    void testIsFromBoard() {
        assertTrue(fieldFromBoard.isFormBoard());
        assertFalse(fieldOfPiece.isFormBoard());
    }

    @Test
    void testGetAdjacentFields() {
		List<Field> adjacentFields = fieldFromBoard.getAdjacentFields();
        Field[] expected = {Field.of(2,2), Field.of(2,3), Field.of(2,4), Field.of(3,2), Field.of(3,4), Field.of(4,2), Field.of(4,3), Field.of(4,4)};

        assertEquals(8, adjacentFields.size());
        assertArrayEquals(expected, adjacentFields.toArray(new Field[0]));
        assertThrows(RuntimeException.class, ()->fieldOfPiece.getAdjacentFields());
    }

    @Test
    void testGetPossibleMoves() {
        List<Move> possibleMoves = fieldFromBoard.getPossibleMoves();
        Field[] expectedEndFields = {Field.of(2,2), Field.of(2,3), Field.of(2,4), Field.of(3,2), Field.of(3,4), Field.of(4,2), Field.of(4,3), Field.of(4,4)};
        Move[] expectedMoves = new Move[8];

        for (int i = 0; i < expectedEndFields.length; i++) {
            expectedMoves[i] = new Move(fieldFromBoard, expectedEndFields[i]);
        }

        assertArrayEquals(expectedMoves, possibleMoves.toArray(new Move[0]));
        assertThrows(RuntimeException.class, ()->fieldOfPiece.getAdjacentFields());
    }

    @Test
    void testToString() {
        String expectedFromBoard = "<3, 3>";
        String expectedOfPiece = "<B, 0>";

        assertEquals(expectedFromBoard, fieldFromBoard.toString());
        assertEquals(expectedOfPiece, fieldOfPiece.toString());
    }

    @Test
    void testCorrectCacheSize() {
        Bot testBot = new Bot(true);
        Board testBoard = new Board();

        testBot.getMove(testBoard);

//        System.out.println(Field.getKnownFields());
        //Może to kiepski test, ale liczba utworzonych pól jest losowa, a 100 pól to lepiej niż kilka tysięcy.
        //W rzeczywistości maksymalna liczba to 38, ale w testach są 3 pola, które nie mogą powstać w wyniku działania
        //algorytmu (<4, 2>, <4, 3> i <4, 4>) zatem test powinien zwracać zawsze liczbę 41. Liczba 38 wynika ze wzoru:
        //8+(Board.MAX_X-Board.MIN_X+2)*(Board.MAX_Y-Board.MIN_Y+2), czyli wszystkie roboty (EvolvedBlueRobot nie
        // może stać na własnym polu) * 2 + wszystkie pola dozwolone na planszy oraz te niedozwolone, które sąsiadują
        // bezpośrednio z jakimś dozwolonym polem. Ostatecznie: 4*2 + 5*6 + 3 = 41.
        //Nie uwzględnia to jednak tego, że maven dokonuje testów jednocześnie, a więc są też wszystkie Fieldy z testów
        //dla pionków, których jest 49 z samej planszy. A zatem liczba pól to około 70.
        assertTrue(Field.countKnownFields() < 100);
    }

    @Test
    void testCompareTo() {
        Field[] fields = new Field[6];
        Field[] modelFields = new Field[6];

        fields[0] = Field.of(2,1);
        fields[1] = Field.of(1, 2);
        fields[2] = Field.of('B', 1);
        fields[3] = Field.of('Y', 1);
        fields[4] = Field.of(1,1);
        fields[5] = Field.of('B', 0);

        modelFields[0] = Field.of(1,1);
        modelFields[1] = Field.of(1,2);
        modelFields[2] = Field.of(2,1);
        modelFields[3] = Field.of('B', 0);
        modelFields[4] = Field.of('B', 1);
        modelFields[5] = Field.of('Y', 1);
        Arrays.sort(fields);
        assertArrayEquals(modelFields, fields);
    }
}