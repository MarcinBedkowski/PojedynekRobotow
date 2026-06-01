package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.InputStream;

/**
 * Represents any piece.
 */
public interface Piece {
	/**
	 * Checks if a move is viable.
	 * @param move a move you want to perform
	 * @param side a side of the player who performs the move
	 * @return true if a move is viable, false otherwise
	 */
	public boolean canMove(Move move, boolean side);
	public char getSign();

	/**
	 * Returns ID of the piece.
	 * @return ID
	 */
	public int getId();

	/**
	 * Returns the path to the file which represents the piece graphically.
	 * @return path to the image file
	 */
	public String getImageStyle();

	/**
	 * Returns the path to the file which represents the reversed piece graphically.
	 * @return path to the reversed image file
	 */
	public String getImageStyleRev();

	@Override
	public boolean equals(Object obj);
}
