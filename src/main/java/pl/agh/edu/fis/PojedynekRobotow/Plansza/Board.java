package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.RedRobot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.TreeMap;

public class Board {
	//private boolean oddTurn = true;
	public static final int MIN_X = 0;
	public static final int MAX_X = 3;
	public static final int MIN_Y = 0;
	public static final int MAX_Y = 4;
	private TreeMap<Field, Piece> gameBoard;
	private ArrayList<Piece> piecesOfSide1;
	private ArrayList<Piece> piecesOfSide2;
	private BoardStatus status = BoardStatus.IN_PROGRESS;

	public Board(){
		gameBoard = new TreeMap<>();
		piecesOfSide1 = new ArrayList<>();
		piecesOfSide2 = new ArrayList<>();

		gameBoard.put(new BoardField(0,0), RedRobot.get());
//        gameBoard.put(new BoardField(0,1), YellowRobot.get());
//        gameBoard.put(new BoardField(0,2), GreenRobot.get());
//        gameBoard.put(new BoardField(1,1), BlueRobot.get());
//        gameBoard.put(new BoardField(1,2), BlueRobot.get());
//        gameBoard.put(new BoardField(0,3), GreenRobot.get());
//        gameBoard.put(new BoardField(1,3), YellowRobot.get());
		gameBoard.put(new BoardField(2,3), RedRobot.get());

		piecesOfSide2.add(gameBoard.get(new BoardField(0,0)));
		piecesOfSide2.add(gameBoard.get(new BoardField(0,1)));
		piecesOfSide2.add(gameBoard.get(new BoardField(0,2)));
		piecesOfSide2.add(gameBoard.get(new BoardField(1,1)));

		piecesOfSide1.add(gameBoard.get(new BoardField(1,2)));
		piecesOfSide2.add(gameBoard.get(new BoardField(0,3)));
		piecesOfSide2.add(gameBoard.get(new BoardField(1,3)));
		piecesOfSide2.add(gameBoard.get(new BoardField(2,3)));
	}

	public void performMove(Move move, boolean side){
		validateMove(move, side);


	}

	public void validateMove(Move move, boolean side){
		Field startField = move.getStart();
		Field endField = move.getEnd();

		if(startField instanceof BoardField boardField){
			if (boardField.getX() < MIN_X || boardField.getX() > MAX_X) throw new RuntimeException("Ruch ze złego zakresu.");
			if (boardField.getY() < MIN_Y || boardField.getY() > MAX_Y) throw new RuntimeException("Ruch ze złego zakresu.");
		}

		if(!gameBoard.containsKey(startField)) throw new RuntimeException("Brak pionka na polu startowym.");

		Piece startPiece = gameBoard.get(startField);
		Collection<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		if(!pieces.contains(startPiece)) throw new RuntimeException("Nie twój pionek.");

		if (endField instanceof KilledField) throw new RuntimeException("Ruch ze złego zakresu.");
		if (endField instanceof BoardField boardField) {
			if (boardField.getX() < MIN_X || boardField.getX() > MAX_X) throw new RuntimeException("Ruch ze złego zakresu.");
			if (boardField.getY() < MIN_Y || boardField.getY() > MAX_Y) throw new RuntimeException("Ruch ze złego zakresu.");
		}

		if(gameBoard.containsKey(endField)){
			Piece endPiece = gameBoard.get(endField);
			if (pieces.contains(endPiece)) throw new RuntimeException("Nie można zbić własnego pionka.");
		}
	}

	@Override
	public String toString(){
		return "board";
	}

}
