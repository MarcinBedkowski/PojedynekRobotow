package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.RedRobot;

import java.util.ArrayList;
import java.util.TreeMap;

public class Board {
	//private boolean oddTurn = true;
	public static final int MIN_X = 0;
	public static final int MAX_X = 3;
	public static final int MIN_Y = 0;
	public static final int MAX_Y = 4;
	private TreeMap<Field, Piece> gameBoard;
	private ArrayList<Piece> killedPiecesOfSide1;
	private ArrayList<Piece> killedPiecesOfSide2;
	private BoardStatus status = BoardStatus.IN_PROGRESS;

	public Board(){
		gameBoard = new TreeMap<>();
		killedPiecesOfSide1 = new ArrayList<>();
		killedPiecesOfSide2 = new ArrayList<>();

		gameBoard.put(new BoardField(0,0), RedRobot.get());
//        gameBoard.put(new BoardField(0,1), YellowRobot.get());
//        gameBoard.put(new BoardField(0,2), GreenRobot.get());
//        gameBoard.put(new BoardField(1,1), BlueRobot.get());
//        gameBoard.put(new BoardField(1,2), BlueRobot.get());
//        gameBoard.put(new BoardField(0,3), GreenRobot.get());
//        gameBoard.put(new BoardField(1,3), YellowRobot.get());
		gameBoard.put(new BoardField(2,3), RedRobot.get());
	}

	public void performMove(Move move, boolean side){

	}

	@Override
	public String toString(){
		return "board";
	}

}
