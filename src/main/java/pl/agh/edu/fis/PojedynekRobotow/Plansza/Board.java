package pl.agh.edu.fis.PojedynekRobotow.Plansza;

import pl.agh.edu.fis.PojedynekRobotow.Pionki.*;

import java.util.*;

/**
 * Represents the board with its pieces and fields containing them.
 */
public class Board {
	//private boolean oddTurn = true;
	public static final int MIN_X = 0;
	public static final int MAX_X = 3;
	public static final int MIN_Y = 0;
	public static final int MAX_Y = 4;
	private final Map<Field, Piece> gameBoard;
	private final Set<Piece> piecesOfSide1;
	private final Set<Piece> piecesOfSide2;
	private BoardStatus status = BoardStatus.IN_PROGRESS;

	/**
	 * Puts all the pieces on the board in a default setting. Adds pieces to lists of certain players.
	 */
	public Board(){
		gameBoard = HashMap.newHashMap(8);
		piecesOfSide1 = HashSet.newHashSet(8);
		piecesOfSide2 = HashSet.newHashSet(8);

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

	/**
	 * Creates a board by copying an already existing one.
	 * @param board a board which is to be copied
	 */
	public Board(Board board) {
		gameBoard = new HashMap<>(board.gameBoard);
		piecesOfSide2 = new HashSet<>(board.piecesOfSide2);
		piecesOfSide1 = new HashSet<>(board.piecesOfSide1);
		status = board.status;
	}

	/**
	 * Returns the current board status.
	 * @return the board's status
	 */
	public BoardStatus getStatus() {
		return status;
	}

	/**
	 * Validates a move and then performs it on the board. Is responsible for evolving a blue robot or ending the game if the move results in so.
	 * @param move a move to be performed
	 * @param side the side of the player who performs the move
	 */
	public void performMove(Move move, boolean side){
		validateMove(move, side);
		Piece startPiece = gameBoard.remove(move.getStart());
		Piece endPiece = gameBoard.remove(move.getEnd());
		Set<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		Set<Piece> opponentPieces = side ? piecesOfSide2 : piecesOfSide1;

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

	/**
	 * Checks if the move is valid. Throws RuntimeException explaining what's wrong otherwise.
	 * @param move a move to be performed
	 * @param side the side which performs the move
	 * @throws RuntimeException if a move is not valid
	 */
	public void validateMove(Move move, boolean side){
		Field startField = move.getStart();
		Field endField = move.getEnd();

		//sprawdzenie pola startowego
		if(startField.isFormBoard()){
			if (startField.getX() < MIN_X || startField.getX() >= MAX_X) throw new RuntimeException("Ruch ze złego zakresu.");
			if (startField.getY() < MIN_Y || startField.getY() >= MAX_Y) throw new RuntimeException("Ruch ze złego zakresu.");
		} else
			if(gameBoard.containsKey(endField))
				throw new RuntimeException("Pole zajęte.");
		if(!gameBoard.containsKey(startField)) throw new RuntimeException("Brak pionka na polu startowym.");

		//sprawdzenie pionka i ruchu
		Piece startPiece = gameBoard.get(startField);
		Set<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		if(!pieces.contains(startPiece)) throw new RuntimeException("Nie twój pionek.");
		if(!startPiece.canMove(move, side)) throw new RuntimeException("Ten pionek nie może wykonać takiego ruchu.");

		//sprawdzenie pola końcowego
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

	/**
	 * Checks if a move can be performed.
	 * @param move a move to be performed
	 * @param side the side which performs the move
	 * @return true if a move is mechanically valid, false otherwise
	 */
	public boolean checkMove(Move move, boolean side){
		Field startField = move.getStart();
		Field endField = move.getEnd();

		//sprawdzenie pola startowego
		if(startField.isFormBoard()){
			if (startField.getX() < MIN_X || startField.getX() >= MAX_X) return false;
			if (startField.getY() < MIN_Y || startField.getY() >= MAX_Y) return false;
		} else
		if(gameBoard.containsKey(endField))
			return false;
		if(!gameBoard.containsKey(startField)) return false;

		//sprawdzenie pionka i ruchu
		Piece startPiece = gameBoard.get(startField);
		Collection<Piece> pieces = side ? piecesOfSide1 : piecesOfSide2;
		if(!pieces.contains(startPiece)) return false;
		if(!startPiece.canMove(move, side)) return false;

		//sprawdzenie pola końcowego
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

	/**
	 * Checks if a field is the end field for a certain player.
	 * @param field the field to be checked
	 * @param side the side of a player
	 * @return true if it is the end field, false otherwise
	 */
	private boolean isEndField(Field field, boolean side) {
		int endY = side ? MIN_Y : (MAX_Y-1);
			return field.getY() == endY;
	}

	/**
	 * Checks if a move from an opponent can be made to a certain field.
	 * @param field a field which safety is to be checked
	 * @param side the field-owning player's side
	 * @return true if any move can be made to the field, false otherwise
	 */
	private Boolean canBeKilled(Field field, boolean side) {
		List<Field> threateningFields = field.getAdjacentFields();

		for(Field tField : threateningFields) {
			if(gameBoard.containsKey(tField)) {
				Piece tPiece = gameBoard.get(tField);
				Set<Piece> enemyPieces = side ? piecesOfSide2 : piecesOfSide1;
				if( enemyPieces.contains(tPiece) && tPiece.canMove(new Move(tField, field), side))
					return true;
			}
		}

		return false;
	}

	/**
	 * Returns a list of all moves that a player can make in a certain moment.
	 * @param side1 the side of the player
	 * @return the list of possible moves
	 */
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

	/**
	 * Returns the piece on a certain field.
	 * @param field the field which is checked for a piece
	 * @return the piece from the field
	 */
	public Piece pieceOnField(Field field) {
		return gameBoard.get(field);
	}

	/**
	 * Checks the ownership of a certain piece.
	 * @param piece a piece whose owner is checked
	 * @return true if the piece belongs to player 1, false otherwise
	 */
	public boolean isSide1(Piece piece) {
		return piecesOfSide1.contains(piece);
	}

	/**
	 * Returns the set of fields that have pieces on them.
	 * @return set of occupied fields
	 */
	public Set<Field> getFields() {
		return gameBoard.keySet();
	}

	/**
	 * Creates board from two-dimensional array of chars. This creator should be used only in tests as its usage can lead to many problems.
	 * It's impossible to create board via default constructor after using this one (generally speaking, it would be hard to use any constructor except copy constructor
	 * after using this one).
	 * It's possible to create invalid board via this constructor.
	 * @param inputArray two-dimensional array of chars representing board, in example:
	 *                  {
	 * 				    {'r', 'y', 'g'},
	 * 				    {'_', 'b', '_'},
	 * 			        {'_', 'B', '_'},
	 * 				    {'G', 'Y', 'R'}
	 * 			        }
	 * 			        b,g,r,y - robots of upper side
	 * 			        B,G,R,Y - robots of bottom size
	 * 			        any unknown sign is interpreted as empty field
	 * 			        there is no way of indicating that there are any captured pieces.
	 */
	public Board(char[][] inputArray) {
		if(inputArray.length != (MAX_Y-MIN_Y)) {
			throw new RuntimeException("Impossible to create Board from that array.");
		}

		int pieceCounter = 0;
		gameBoard = HashMap.newHashMap(8);
		piecesOfSide1 = HashSet.newHashSet(8);
		piecesOfSide2 = HashSet.newHashSet(8);

		for (int i = MIN_Y; i < MAX_Y; i++) {
			if (inputArray[i].length != (MAX_X-MIN_X)) throw new RuntimeException("Impossible to create Board from that array.");
			for (int j = MIN_X; j < MAX_X; j++) {
				switch (inputArray[i][j]){
					case 'b':
						gameBoard.put(Field.of(j,i), BlueRobot.get(pieceCounter));
						piecesOfSide2.add(BlueRobot.get(pieceCounter++));
						break;
					case 'e':
						gameBoard.put(Field.of(j,i), EvolvedBlueRobot.get(pieceCounter));
						piecesOfSide2.add(EvolvedBlueRobot.get(pieceCounter++));
						break;
					case 'g':
						gameBoard.put(Field.of(j,i), GreenRobot.get(pieceCounter));
						piecesOfSide2.add(GreenRobot.get(pieceCounter++));
						break;
					case 'r':
						gameBoard.put(Field.of(j,i), RedRobot.get(pieceCounter));
						piecesOfSide2.add(RedRobot.get(pieceCounter++));
						break;
					case 'y':
						gameBoard.put(Field.of(j,i), YellowRobot.get(pieceCounter));
						piecesOfSide2.add(YellowRobot.get(pieceCounter++));
						break;
					case 'B':
						gameBoard.put(Field.of(j,i), BlueRobot.get(pieceCounter));
						piecesOfSide1.add(BlueRobot.get(pieceCounter++));
						break;
					case 'E':
						gameBoard.put(Field.of(j,i), EvolvedBlueRobot.get(pieceCounter));
						piecesOfSide1.add(EvolvedBlueRobot.get(pieceCounter++));
						break;
					case 'G':
						gameBoard.put(Field.of(j,i), GreenRobot.get(pieceCounter));
						piecesOfSide1.add(GreenRobot.get(pieceCounter++));
						break;
					case 'R':
						gameBoard.put(Field.of(j,i), RedRobot.get(pieceCounter));
						piecesOfSide1.add(RedRobot.get(pieceCounter++));
						break;
					case 'Y':
						gameBoard.put(Field.of(j,i), YellowRobot.get(pieceCounter));
						piecesOfSide1.add(YellowRobot.get(pieceCounter++));
						break;
				}
			}
		}

	}
}
