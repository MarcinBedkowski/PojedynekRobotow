package pl.edu.agh.fis.PojedynekRobotow.Plansza;

import java.util.*;

/**
 * Represents a field with its coordinates.
 */
public class Field implements Comparable<Field> {

	/**
	 * Contains all known fields at certain point in time.
	 */
	private static final Map<XYPair, Field> knownFields = HashMap.newHashMap(38);
	private final int x;
	private final int y;
	private final boolean formBoard;

	private Field(int x,  int y, boolean formBoard) {
		this.x = x;
		this.y = y;
		this.formBoard = formBoard;
	}

	/**
	 * Returns a field with given coordinates. If it is not yet in knownFields, it will be created and added.
	 * @param x the X coordinate of the field
	 * @param y the Y coordinate of the field
	 * @return a field with given coordinates
	 */
	public static Field of(int x, int y){
//		for(Field field : knownFields)
//			if(field.x == x && field.y == y)
//				return field;
//
//		Field unknownField = new Field(x, y, true);
//		knownFields.add(unknownField);
//		return unknownField;
		XYPair fieldRequest = new XYPair(x,y);
		if(!knownFields.containsKey(fieldRequest)) {
			knownFields.put(fieldRequest, new Field(x,y,true));
		}

		return knownFields.get(fieldRequest);
	}

	/**
	 * Returns a field with given sign and index. If it is not yet in knownFields, it will be created and added.
	 * @param sign the sign of the field
	 * @param index the index of the field
	 * @return a field with given attributes
	 */
	public static Field of(char sign, int index){

		XYPair fieldRequest = new XYPair((int)sign,index);
		if(!knownFields.containsKey(fieldRequest))
			knownFields.put(fieldRequest, new Field((int)sign,index,false));

		return knownFields.get(fieldRequest);
	}

	/**
	 * Returns the X coordinate of the field.
	 * @return the X coordinatae of the field
	 */
	public int getX() {
		return x;
	}

	/**
	 * Returns the Y coordinate of the field.
	 * @return the Y coordinatae of the field
	 */
	public int getY() {
		return y;
	}

	/**
	 * Checks if the field is formboard
	 * @return true if the field is formboard, false otherwise
	 */
	public boolean isFormBoard() {
		return formBoard;
	}

	/**
	 * Returns a list of all the adjacent fields if the field is from board otherwise throws RunTimeException.
	 * @return a list containing all the adjacent fields
	 */
	public List<Field> getAdjacentFields() {
		ArrayList<Field> adjacentFields = new ArrayList<>();

		if(!isFormBoard())
			throw new RuntimeException("This field is not from board");

		for(int i = this.x-1; i <= this.x+1; i++) {
			for (int j = this.y-1; j <= this.y+1 ; j++) {
				if(this.x != i || this.y != j) {
					adjacentFields.add(Field.of(i,j));
				}
			}
		}

		return adjacentFields;
	}

	/**
	 * Returns a list of all the moves that can be carried out from a field. Works properly only for fields from board.
	 * @return a list of all the possible moves
	 */
	public List<Move> getPossibleMoves() {
		List<Move> out = new ArrayList<>();

		for(Field field : getAdjacentFields()) {
			out.add(new Move(this, field));
		}

		return out;
	}

	/**
	 * Returns size of knownFields, which is amount of unique fields created this game.
	 * @return size of knownFields
	 */
	public static int countKnownFields() {
		return knownFields.size();
	}

	/**
	 * Returns unmodifiable collection of unique Fields crated this game.
	 * @return collection of unique Fields created this game
	 */
	public static Collection<Field> getKnownFields() {
		return Collections.unmodifiableCollection(knownFields.values());
	}

	@Override
	public int compareTo(Field other){
		if(x == other.x)
			return Integer.compare(y, other.y);
		else
			return Integer.compare(x, other.x);
	}

	@Override
	public String toString(){
		if(formBoard)
			return "<" + x + ", " + y + ">";
		else
			return "<" + (char)x + ", " + y + ">";
	}

	@Override
	public boolean equals(Object other){
		if(other == null)
			return false;

		if(other instanceof Field field)
			return x == field.x && y == field.y;
		else
			return false;
	}
}

/**
 * Record that represents x, y coordinates of field, used as key in knownFields.
 * @param x coordinate x (horizontally)
 * @param y coordinate y (vertically)
 */
record XYPair (int x, int y) {}
