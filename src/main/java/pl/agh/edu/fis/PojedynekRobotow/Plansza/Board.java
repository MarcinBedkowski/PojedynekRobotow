package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import pl.agh.edu.fis.PojedynekRobotow.Pionki.*;

import java.util.*;

public class Board {
	//private boolean oddTurn = true;
	public static final int MIN_X = 0;
	public static final int MAX_X = 3;
	public static final int MIN_Y = 0;
	public static final int MAX_Y = 4;
	private final TreeMap<Field, Piece> gameBoard;
	private final ArrayList<Piece> piecesOfSide1;
	private final ArrayList<Piece> piecesOfSide2;
	private BoardStatus status = BoardStatus.IN_PROGRESS;

	public Board(){
		gameBoard = new TreeMap<>();
		piecesOfSide1 = new ArrayList<>();
		piecesOfSide2 = new ArrayList<>();

		gameBoard.put(Field.of(0,0), RedRobot.get(0));
        gameBoard.put(Field.of(1,0), YellowRobot.get(0));
        gameBoard.put(Field.of(2,0), GreenRobot.get(0));
        gameBoard.put(Field.of(1,1), BlueRobot.get(0));
        gameBoard.put(Field.of(1,2), BlueRobot.get(1));
        gameBoard.put(Field.of(0,3), GreenRobot.get(1));
        gameBoard.put(Field.of(1,3), YellowRobot.get(1));
		gameBoard.put(Field.of(2,3), RedRobot.get(1));

		piecesOfSide2.add(gameBoard.get(Field.of(0,0)));
		piecesOfSide2.add(gameBoard.get(Field.of(1,0)));
		piecesOfSide2.add(gameBoard.get(Field.of(2,0)));
		piecesOfSide2.add(gameBoard.get(Field.of(1,1)));

		piecesOfSide1.add(gameBoard.get(Field.of(1,2)));
		piecesOfSide1.add(gameBoard.get(Field.of(0,3)));
		piecesOfSide1.add(gameBoard.get(Field.of(1,3)));
		piecesOfSide1.add(gameBoard.get(Field.of(2,3)));
	}

	public Board(Board board) {
		gameBoard = new TreeMap<>(board.gameBoard);
		piecesOfSide2 = new ArrayList<>(board.piecesOfSide2);
		piecesOfSide1 = new ArrayList<>(board.piecesOfSide1);
		status = board.status;
	}

	public BoardStatus getStatus() {
		return status;
	}

	public void performMove(Move move, boolean side){
		validateMove(move, side);
		Piece startPiece = gameBoard.remove(move.getStart());
		Piece endPiece = gameBoard.remove(move.getEnd());
		List<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		List<Piece> opponentPieces = side ? piecesOfSide2 : piecesOfSide1;

		if( (startPiece.getSign() == 'B') && (move.getStart().isFormBoard()) && (isEndField(move.getEnd(), side) ) ) {
			Piece otherStartPiece = EvolvedBlueRobot.get(startPiece.getId());
			gameBoard.put(move.getEnd(), otherStartPiece);
			pieces.remove(startPiece);
			pieces.add(otherStartPiece);
		}else{
			gameBoard.put(move.getEnd(), startPiece);
		}

		if(endPiece != null) {
			if(endPiece.getSign() == 'E') {
				Piece otherEndPiece = BlueRobot.get(endPiece.getId());
				gameBoard.put(Field.of(otherEndPiece.getSign(), otherEndPiece.getId()), otherEndPiece);
				opponentPieces.remove(endPiece);
				pieces.add(otherEndPiece);
			} else {
				gameBoard.put(Field.of(endPiece.getSign(), endPiece.getId()), endPiece);
				opponentPieces.remove(endPiece);
				pieces.add(endPiece);
				if(endPiece.getSign() == 'Y')
					status = side ? BoardStatus.SIDE1 : BoardStatus.SIDE2;
			}
		}

		if(startPiece.getSign() == 'Y')
			if (isEndField(move.getEnd(), side))
				if (!canBeKilled(move.getEnd(), side))
					status = side ? BoardStatus.SIDE1 : BoardStatus.SIDE2;
//				else
//					status = side ? BoardStatus.SIDE2 : BoardStatus.SIDE1;
	}

	public void validateMove(Move move, boolean side){
		Field startField = move.getStart();
		Field endField = move.getEnd();

		if(startField.isFormBoard()){
			if (startField.getX() < MIN_X || startField.getX() >= MAX_X) throw new RuntimeException("Ruch ze złego zakresu.");
			if (startField.getY() < MIN_Y || startField.getY() >= MAX_Y) throw new RuntimeException("Ruch ze złego zakresu.");
		} else
			if(gameBoard.containsKey(endField))
				throw new RuntimeException("Pole zajęte.");

		if(!gameBoard.containsKey(startField)) throw new RuntimeException("Brak pionka na polu startowym.");
		//--------------------------------------------------------------
		Piece startPiece = gameBoard.get(startField);
		Collection<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		//--------------------------------------------------------------
		if(!pieces.contains(startPiece)) throw new RuntimeException("Nie twój pionek.");

		if(!startPiece.canMove(move, side)) throw new RuntimeException("Ten pionek nie może wykonać takiego ruchu.");

		if (!endField.isFormBoard())
			throw new RuntimeException("Ruch ze złego zakresu.");
		else {
			if (endField.getX() < MIN_X || endField.getX() >= MAX_X) throw new RuntimeException("Ruch ze złego zakresu.");
			if (endField.getY() < MIN_Y || endField.getY() >= MAX_Y) throw new RuntimeException("Ruch ze złego zakresu.");
		}

		if(gameBoard.containsKey(endField)){
			Piece endPiece = gameBoard.get(endField);
			if (pieces.contains(endPiece)) throw new RuntimeException("Nie można zbić własnego pionka.");
		}
	}

	public boolean checkMove(Move move, boolean side){
		Field startField = move.getStart();
		Field endField = move.getEnd();

		if(startField.isFormBoard()){
			if (startField.getX() < MIN_X || startField.getX() >= MAX_X) return false;
			if (startField.getY() < MIN_Y || startField.getY() >= MAX_Y) return false;
		} else
		if(gameBoard.containsKey(endField))
			return false;

		if(!gameBoard.containsKey(startField)) return false;
		//--------------------------------------------------------------
		Piece startPiece = gameBoard.get(startField);
		Collection<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		//--------------------------------------------------------------
		if(!pieces.contains(startPiece)) return false;

		if(!startPiece.canMove(move, side)) return false;

		if (!endField.isFormBoard())
			return false;
		else {
			if (endField.getX() < MIN_X || endField.getX() >= MAX_X) return false;
			if (endField.getY() < MIN_Y || endField.getY() >= MAX_Y) return false;
		}

		if(gameBoard.containsKey(endField)){
			Piece endPiece = gameBoard.get(endField);
			return !pieces.contains(endPiece);
		}

		return true;
	}

	private boolean isEndField(Field field, boolean side) {
		int endY = side ? MIN_Y : (MAX_Y-1);
			return field.getY() == endY;
	}

	private Boolean canBeKilled(Field field, boolean side) {
		List<Field> threateningFields = field.getAdjacentFields();

		for(Field tField : threateningFields) {
			if(gameBoard.containsKey(tField)) {
				Piece tPiece = gameBoard.get(tField);
				List<Piece> enemyPieces = side ? piecesOfSide2 : piecesOfSide1;
				if( enemyPieces.contains(tPiece) && tPiece.canMove(new Move(tField, field), side))
					return true;
			}
		}

		return false;
	}

	public List<Move> getAllPossibleMoves(boolean side1){
		List<Move> allPossibleMoves = new ArrayList<>();
		List<Field> adjacentFields;
		Move testMove;

		for(Field field : gameBoard.keySet()){
			if(field.isFormBoard()){
				adjacentFields = field.getAdjacentFields();

				for(Field adjacentField : adjacentFields) {
					testMove = new Move(field, adjacentField);

					if(checkMove(testMove, side1))
						allPossibleMoves.add(testMove);
				}
			} else {
				for (int i = MIN_X; i < MAX_X; i++) {
					for (int j = MIN_Y; j < MAX_Y; j++) {
						testMove = new Move(field, Field.of(i,j));

						if(checkMove(testMove, side1))
							allPossibleMoves.add(testMove);
					}
				}

			}
		}

		return allPossibleMoves;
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
			if (!field.isFormBoard()) {
				if (piecesOfSide1.contains(testedPiece)) {
					tail.append(field);
					tail.append(" ");
				} else {
					head.append(field);
					head.append(" ");
				}
			} else{
				if(piecesOfSide1.contains(testedPiece)) {
					gameBoardImage[field.getX()][field.getY()] = testedPiece.getSign();
				} else {
					gameBoardImage[field.getX()][field.getY()] = Character.toLowerCase( testedPiece.getSign() );
				}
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

	public Piece pieceOnField(Field field) {
		return gameBoard.get(field);
	}

	public boolean isSide1(Piece piece) {
		return piecesOfSide1.contains(piece);
	}

	public Set<Field> getFields() {
		return gameBoard.keySet();
	}
}
