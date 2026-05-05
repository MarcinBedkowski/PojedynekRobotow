package pl.agh.edu.fis.PojedynekRobotow.Plansza;

public class Move {
	private final Field start;
	private final Field end;

	public Move(Field start, Field end){
		this.start = start;
		this.end = end;
	}

	public Field getStart() {return start;}
	public Field getEnd() {return end;}

	@Override
	public String toString(){
		return start + "->" + end;
	}
}
