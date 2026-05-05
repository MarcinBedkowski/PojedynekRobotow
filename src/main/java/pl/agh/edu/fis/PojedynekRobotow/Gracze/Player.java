package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

//Trzeba wyświetlić planszę i zapytać gracza o ruch (w przypadku człowieka).
//Bez sprawdzania ruchu.
public interface Player {
	public Move getMove(Board board);
}
