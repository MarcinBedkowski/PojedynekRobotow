package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UCTTest {
	@Test
	void testUctValueNewNode(){
		double expected = Double.MAX_VALUE;

		assertEquals(expected,UCT.uctValue(1,0,0));
	}

	@Test
	void testUCTValue(){
		int parentVisitCount=100;
		int winCount=1;
		int visitCount=2;
		double expected = (double)winCount/visitCount+Math.sqrt(2*Math.log(parentVisitCount)/visitCount);
		assertEquals(expected,UCT.uctValue(parentVisitCount,winCount,visitCount));
	}

}