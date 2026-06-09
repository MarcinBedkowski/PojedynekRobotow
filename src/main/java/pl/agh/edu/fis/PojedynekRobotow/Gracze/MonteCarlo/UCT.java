package pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo;

import java.util.Collections;

/**
 * Implements UCT formula used to search trees.
 */
public class UCT {
	/**
	 * Returns the UCT value calculated using certain formula.
	 * @param totalVisit total count of visits
	 * @param nodeWinScore the win count of certain node
	 * @param nodeVisit visit count of a certain node
	 * @return the UCT value
	 */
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
