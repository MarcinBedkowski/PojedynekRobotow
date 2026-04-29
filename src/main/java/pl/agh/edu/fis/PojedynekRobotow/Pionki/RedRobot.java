package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public class RedRobot implements Piece {
	public static RedRobot get(){
		return null;
	}

	@Override
	public boolean canMove(Move move) {
		return false;
	}
}
