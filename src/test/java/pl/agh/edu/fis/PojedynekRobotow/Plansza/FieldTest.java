package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class FieldTest {
    private final Field[] fields = new Field[6];
    private final Field[] modelFields = new Field[6];

    @Test
    void compareTo() {
        fields[0] = new BoardField(2,1);
        fields[1] = new BoardField(1, 2);
        fields[2] = new KilledField('B', 1);
        fields[3] = new KilledField('Y', 1);
        fields[4] = new BoardField(1,1);
        fields[5] = new KilledField('B', 0);

        modelFields[0] = new KilledField('B', 0);
        modelFields[1] = new KilledField('B', 1);
        modelFields[2] = new KilledField('Y', 1);
        modelFields[3] = new BoardField(1,1);
        modelFields[4] = new BoardField(1,2);
        modelFields[5] = new BoardField(2,1);
        Arrays.sort(fields);
        assertArrayEquals(modelFields, fields);
    }
}