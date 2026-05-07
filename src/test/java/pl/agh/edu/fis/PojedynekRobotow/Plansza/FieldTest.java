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
    void testToString() {

    }

    @Test
    void testCompareTo() {
        fields[0] = Field.of(2,1);
        fields[1] = Field.of(1, 2);
        fields[2] = Field.of('B', 1);
        fields[3] = Field.of('Y', 1);
        fields[4] = Field.of(1,1);
        fields[5] = Field.of('B', 0);

        modelFields[3] = Field.of('B', 0);
        modelFields[4] = Field.of('B', 1);
        modelFields[5] = Field.of('Y', 1);
        modelFields[0] = Field.of(1,1);
        modelFields[1] = Field.of(1,2);
        modelFields[2] = Field.of(2,1);
        Arrays.sort(fields);
        assertArrayEquals(modelFields, fields);
    }

    @Test
    void testOf() {
        Field field1 = Field.of(0,0);
        Field field2 = Field.of(0,0);

        assertSame(field2, field1);

        Field field3 = Field.of('T',0);
        Field field4 = Field.of('T',0);

        assertSame(field4, field3);
    }

    @Test
    void testGetAdjacentFields() {
        Field boardField = Field.of(0,0);

        List<Field> adjacent = boardField.getAdjacentFields();
        assertEquals(8, adjacent.size());
    }
}