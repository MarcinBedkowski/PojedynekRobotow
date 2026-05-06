package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UCTTest {

	@Test
	void uctValue() {
		System.out.println(UCT.uctValue(2,1,1));
		System.out.println(Double.compare(1,2));
	}

}