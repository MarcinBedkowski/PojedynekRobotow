package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

//Trzeba wyświetlić planszę i zapytać gracza o ruch (w przypadku człowieka).
//Bez sprawdzania ruchu.
public abstract class Player {
	private final boolean side1;		//Bo tak sobie pomyślałem, że gracze mogli by wiedzieć którzy są
	public Player(boolean side1){
		this.side1 = side1;
	}
	public abstract Move getMove(Board board);
	public boolean isSide1(){
		return side1;
	}
}
