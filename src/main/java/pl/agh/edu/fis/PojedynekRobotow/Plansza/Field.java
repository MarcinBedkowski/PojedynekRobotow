package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import java.util.*;

//Obawiam się, że implementacja Comparable nie jest już potrzebna.
public class Field implements Comparable<Field> {
	private static final Map<XYPair, Field> knownFields = HashMap.newHashMap(38);
	private final int x;
	private final int y;
	private final boolean formBoard;

	private Field(int x,  int y, boolean formBoard) {
		this.x = x;
		this.y = y;
		this.formBoard = formBoard;
	}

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

	public static Field of(char sign, int index){
//		for(Field field : knownFields)
//			if(field.x == (int)sign && field.y == index)
//				return field;
//
//		Field unknownField = new Field((int)sign, index, false);
//		knownFields.add(unknownField);
//		return unknownField;

		XYPair fieldRequest = new XYPair((int)sign,index);
		if(!knownFields.containsKey(fieldRequest))
			knownFields.put(fieldRequest, new Field((int)sign,index,false));

		return knownFields.get(fieldRequest);
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public boolean isFormBoard() {
		return formBoard;
	}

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

	public List<Move> getPossibleMoves() {
		List<Move> out = new ArrayList<>();

		for(Field field : getAdjacentFields()) {
			out.add(new Move(this, field));
		}

		return out;
	}

	public static int countKnownFields() {
		return knownFields.size();
	}

	//Używać tylko do testów.
	public static Collection<Field> getKnownFields() {
		return Collections.unmodifiableCollection(knownFields.values());
	}

	//Jeżeli użyjemy HashMap zamiast TreeMap to compareTo nie jest potrzebne.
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

	//Ponieważ Field ma cache i nie powinny występować dwa takie same obiekty, to equals nie jest potrzebne.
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

record XYPair (int x, int y) {}
