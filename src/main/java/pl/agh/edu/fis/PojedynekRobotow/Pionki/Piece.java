package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.InputStream;

public interface Piece {
	public boolean canMove(Move move, boolean side);
	public char getSign();
	public int getId();
	public String getImageStyle();
	public String getImageStyleRev();

	@Override
	public boolean equals(Object obj);
}
