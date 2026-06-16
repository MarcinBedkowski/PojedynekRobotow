package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import java.util.Comparator;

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

	@Override
	public boolean equals (Object obj) {
		if(obj == null)
			return false;

		if(obj instanceof Move move) {
			return move.getStart() == start && move.getEnd() == end;			//Nie ma konieczności, żeby użyć 'start.equals(move.getStart())' bo jest cache na Field.
		} else {
			return false;
		}
	}

	public static Comparator<Move> getComparator() {
		return (a, b)->{
			if(a.getStart() == b.getStart() && a.getEnd() == b.getEnd()) {
				return 0;
			} else if (a.getStart() == b.getStart()){
				return a.getEnd().compareTo(b.getEnd());
			} else {
				return a.getStart().compareTo(b.getStart());
			}
		};
	}
}
