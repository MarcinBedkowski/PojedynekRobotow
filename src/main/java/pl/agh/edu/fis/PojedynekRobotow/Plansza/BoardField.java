package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

public class BoardField implements Field {
	private static final TreeSet<BoardField> knownBoardFields = new TreeSet<>();
	private final int x;
	private final int y;

	public static BoardField of(int x, int y)
	{
		for(BoardField boardField : knownBoardFields){
			if(boardField.x == x && boardField.y == y) {
				return boardField;
			}
		}

		BoardField newBoardField = new BoardField(x, y);
		knownBoardFields.add(newBoardField);
		return newBoardField;
	}

	private BoardField(int x, int y){
		this.x = x;
		this.y = y;
	}

	public int getX() {return x;};
	public int getY() {return y;};

	public List<Field> getAdjacentFields() {
		ArrayList<Field> adjacentFields = new ArrayList<>();

		for(int i = this.x-1; i <= this.x+1; i++) {
			for (int j = this.y-1; j <= this.y+1 ; j++) {
				if(this.x != i || this.y != j) {
					adjacentFields.add(BoardField.of(i,j));
				}
			}
		}

		return adjacentFields;
	}

	@Override
	public String toString(){
		return "<" + x  + ", " + y + ">";
	}

	@Override
	public boolean equals(Object other){
		if(other == null) return false;
		if(other instanceof BoardField boardField) return (this.x == boardField.x && this.y == boardField.y);
		else return false;
	}

	@Override
	public int compareTo(Field other){
		if(other == null) throw new NullPointerException();

		if(this == other) {
			return 0;
		} else if (other instanceof BoardField boardField) {
			if (this.x == boardField.x) {
				return Integer.compare(this.y, boardField.y);
			} else {
				return Integer.compare(this.x, boardField.x);
			}
		} else if (other instanceof KilledField){
			return 1;
		} else {
			throw new RuntimeException("Nieznany rodzaj pola.");
		}
	}


}
