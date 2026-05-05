package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FieldTest {
    private final Field[] fields = new Field[6];
    private final Field[] modelFields = new Field[6];

    @Test
    void compareTo() {
        fields[0] = BoardField.of(2,1);
        fields[1] = BoardField.of(1, 2);
        fields[2] = KilledField.of('B', 1);
        fields[3] = KilledField.of('Y', 1);
        fields[4] = BoardField.of(1,1);
        fields[5] = KilledField.of('B', 0);

        modelFields[0] = KilledField.of('B', 0);
        modelFields[1] = KilledField.of('B', 1);
        modelFields[2] = KilledField.of('Y', 1);
        modelFields[3] = BoardField.of(1,1);
        modelFields[4] = BoardField.of(1,2);
        modelFields[5] = BoardField.of(2,1);
        Arrays.sort(fields);
        assertArrayEquals(modelFields, fields);
    }

    @Test
    void testOf() {
        Field field1 = BoardField.of(0,0);
        Field field2 = BoardField.of(0,0);

        assertSame(field2, field1);

        Field field3 = KilledField.of('T',0);
        Field field4 = KilledField.of('T',0);

        assertSame(field4, field3);
    }

    @Test
    void testGetAdjacentFields() {
        BoardField boardField = BoardField.of(0,0);

        List<Field> adjacent = boardField.getAdjacentFields();
        assertEquals(8, adjacent.size());
    }
}