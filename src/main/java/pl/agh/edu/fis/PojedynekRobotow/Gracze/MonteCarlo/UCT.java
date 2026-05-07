package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import java.util.Collections;

public class UCT {
	public static double uctValue(int totalVisit, double nodeWinScore, int nodeVisit) {
		if(nodeVisit == 0){
			return Double.MAX_VALUE;
		}
		return ((double) nodeWinScore/(double) nodeVisit) + Math.sqrt(2*Math.log(totalVisit) / (double) nodeVisit);
	}

	public static Node findBestNodeWithUCT(Node node){
		return Collections.max(node.getChildren());
	}
}
