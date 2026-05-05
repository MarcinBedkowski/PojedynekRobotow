package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public interface Piece {
	public boolean canMove(Move move, boolean side);
	public char getSign();
	public int getId();

	@Override
	public boolean equals(Object obj);
}
