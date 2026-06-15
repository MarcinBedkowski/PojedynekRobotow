package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

/**
 * Abstract class representing a player.
 */
public abstract class Player {
	private final boolean side1;

	/**
	 * Creates a player on a certain side of the board.
	 * @param side1 a side on which a player plays
	 */
	public Player(boolean side1){
		this.side1 = side1;
	}

	/**
	 * Gets a move from the player to perform.
	 * @param board current board status
	 * @return a move to be performed
	 */
	public abstract Move getMove(Board board);

	/**
	 * Returns information on which side is the player on.
	 * @return true if player is on side 1, false otherwise
	 */
	public boolean isSide1(){
		return side1;
	}
}
