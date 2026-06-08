package pl.agh.edu.fis.PojedynekRobotow.Plansza;

/**
 * Represents a move of a piece.
 */
public class Move {
	private final Field start;
	private final Field end;

	/**
	 * Creates a move from one field to another.
	 * @param start the field on which a move starts
	 * @param end the field on which a move ends
	 */
	public Move(Field start, Field end){
		this.start = start;
		this.end = end;
	}

	/**
	 * Returns the field on which a move starts.
	 * @return start field
	 */
	public Field getStart() {return start;}

	/**
	 * Returns the field on which a move ends.
	 * @return end field
	 */
	public Field getEnd() {return end;}

	@Override
	public String toString(){
		return start + "->" + end;
	}
}
