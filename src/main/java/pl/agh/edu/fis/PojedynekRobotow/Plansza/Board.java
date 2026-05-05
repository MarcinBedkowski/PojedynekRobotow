package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import pl.agh.edu.fis.PojedynekRobotow.Pionki.*;

import java.util.ArrayList;
import java.util.Arrays;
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


//		//--Tego ma docelowo nie być.--
//		Piece testPiece = new Piece() {
//			@Override
//			public boolean canMove(Move move) {
//				return true;
//			}
//
//			@Override
//			public char getSign() {
//				return 'T';
//			}
//
//			@Override
//			public int getId(){
//				return 0;
//			}
//
//			@Override
//			public boolean equals(Object obj) {return false; }
//		};
//		//-----------------------------

		gameBoard.put(new BoardField(0,0), RedRobot.get(0)); // Chcemy mieć na przykład RedPiece.get() zamiast testPiece.
        gameBoard.put(new BoardField(1,0), YellowRobot.get(0));
        gameBoard.put(new BoardField(2,0), GreenRobot.get(0));
        gameBoard.put(new BoardField(1,1), BlueRobot.get(0));
        gameBoard.put(new BoardField(1,2), BlueRobot.get(1));
        gameBoard.put(new BoardField(0,3), GreenRobot.get(1));
        gameBoard.put(new BoardField(1,3), YellowRobot.get(1));
		gameBoard.put(new BoardField(2,3), RedRobot.get(1));

		piecesOfSide2.add(gameBoard.get(new BoardField(0,0)));
		piecesOfSide2.add(gameBoard.get(new BoardField(0,1)));
		piecesOfSide2.add(gameBoard.get(new BoardField(0,2)));
		piecesOfSide2.add(gameBoard.get(new BoardField(1,1)));

		piecesOfSide1.add(gameBoard.get(new BoardField(1,2)));
		piecesOfSide1.add(gameBoard.get(new BoardField(0,3)));
		piecesOfSide1.add(gameBoard.get(new BoardField(1,3)));
		piecesOfSide1.add(gameBoard.get(new BoardField(2,3)));
	}

	public void performMove(Move move, boolean side){
		validateMove(move, side);
		Piece startPiece = gameBoard.remove(move.getStart());
		Piece endPiece = gameBoard.remove(move.getEnd());

		gameBoard.put(move.getEnd(), startPiece);
		if(endPiece != null) gameBoard.put(new KilledField(endPiece.getSign(), endPiece.getId()), endPiece);
		//tutaj chyba if(endPiece instanceof EvolvedBlueRobot robot)endPiece=BlueRobot(robot); w srodku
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

		if(!startPiece.canMove(move, side)) throw new RuntimeException("Ten pionek nie może wykonać takiego ruchu.");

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
		StringBuilder head = new StringBuilder("Zbite piony: ");
		StringBuilder middle = new StringBuilder();
		StringBuilder tail = new StringBuilder("Zbite piony: ");
		char[][] gameBoardImage = new char[MAX_X - MIN_X][MAX_Y - MIN_Y];
		Piece testedPiece;

		for (int i = MIN_X; i < MAX_X; i++) {
			Arrays.fill(gameBoardImage[i], '_');
		}

		for (int i = MIN_X; i < MAX_X; i++){
			middle.append('\t');
			middle.append(i);
		}
		middle.append('\n');

		for(Field field : gameBoard.keySet()) {
			testedPiece = gameBoard.get(field);
			if (field instanceof KilledField) {
				if (piecesOfSide1.contains(testedPiece)) {
					tail.append(testedPiece.getSign());
					tail.append(" ");
				} else {
					head.append(testedPiece.getSign());
					head.append(" ");
				}
			} else if (field instanceof BoardField boardField) {
				gameBoardImage[boardField.getX()][boardField.getY()] = testedPiece.getSign();
			} else {
				throw new RuntimeException("Nieznany rodzaj pionka.");
			}
		}

		for (int i = MIN_Y; i < MAX_Y; i++) {
			middle.append(i);
			middle.append('\t');
			for (int j = MIN_X; j < MAX_X; j++) {
				middle.append(gameBoardImage[j][i]);
				middle.append('\t');
			}
			middle.append('\n');
		}
		head.append('\n');
		tail.append('\n');

		return head.toString() + middle.toString() + tail.toString();
	}

}
