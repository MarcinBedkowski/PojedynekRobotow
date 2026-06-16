package pl.edu.agh.fis.PojedynekRobotow.Gracze;

import pl.edu.agh.fis.PojedynekRobotow.Gracze.MonteCarlo.Node;
import pl.edu.agh.fis.PojedynekRobotow.Gracze.MonteCarlo.Tree;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Board;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import java.util.List;
import java.util.Random;

/**
 * Represents a computer-controlled player. The bot uses the Monte Carlo Tree Search algorithm.
 */
public class Bot extends Player {
	private long moveTime;
	/**
	 * Creates a bot playing on the selected side of the board with default time for move (3 seconds).
	 * @param side1 true if the bot plays on side 1, false otherwise
	 */
	public Bot(boolean side1) {
		super(side1);
		moveTime=3_000;
	}

	/**
	 * Creates a bot playing on the selected side of the board with given time for move.
	 * @param side1 true if the bot plays on side 1, false otherwise
	 * @param time amount of time in milliseconds bot can use to calculate next move
	 */
	public Bot(boolean side1,long time) {
		super(side1);
		moveTime=time;
	}


	/**
	 * Calculates and returns the best move for the current board state.
	 * @param board current board state
	 * @return the move chosen by the bot
	 */
	@Override
	public Move getMove(Board board){
		long end = System.currentTimeMillis() + moveTime;
		int iter = 0;

		Tree monteTree = new Tree(board, isSide1());
		Node rootNode = monteTree.getRoot();

		while (System.currentTimeMillis() < end){
			Node promisingNode = selectPromisingNode(rootNode);
			if(promisingNode.getBoardImage().getStatus() == BoardStatus.IN_PROGRESS){
				expandNode(promisingNode);
			}

			if(!promisingNode.getChildren().isEmpty()){
				promisingNode = promisingNode.getRandomChild();
			}

			BoardStatus result = simulateRandomPlayout(promisingNode);
			backPropagation(promisingNode, result);
		}

		Node winnerNode = getMostPopularChild(monteTree.getRoot());
		return winnerNode.getLastMove();
	}

	/**
	 * Selects the most promising node in the search tree using the UCT formula.
	 * @param parentNode starting node
	 * @return the most promising node
	 */
	private Node selectPromisingNode(Node parentNode){
		Node node = parentNode;
		while(!node.getChildren().isEmpty()){
			node = node.findBestNodeWithUCT();
		}
		return node;
	}

	/**
	 * Expands the given node by generating all possible child nodes.
	 * @param node node to expand
	 */
	private void expandNode(Node node){
		List<Move> possibleMoves = node.getBoardImage().getAllPossibleMoves(node.isSide1());
		for(Move move : possibleMoves){
			Node childNode = new Node(node.getBoardImage(), move, node.isSide1());
			childNode.setParent(node);
			node.getChildren().add(childNode);
		}
	}

	/**
	 * Simulates a random playout from the given node until the game ends.
	 * @param node starting node for the simulation
	 * @return the final BoardStatus of the simulated game
	 */
	private BoardStatus simulateRandomPlayout(Node node){
		Board tempBoard = new Board(node.getBoardImage());
		Random gen = new Random();
		List<Move> possibleMoves;
		Move nextMove;
		boolean currentTurn = node.isSide1();
		int randomIndex;

		while(tempBoard.getStatus() == BoardStatus.IN_PROGRESS){
			possibleMoves = tempBoard.getAllPossibleMoves(currentTurn);
			randomIndex = gen.nextInt(possibleMoves.size());
			nextMove = possibleMoves.get(randomIndex);

			tempBoard.performMove(nextMove, currentTurn);
			currentTurn = !currentTurn;
		}
		return tempBoard.getStatus();
	}

	/**
	 * Propagates the simulation result back through the tree by updating visit and win counts.
	 * @param node node from which the propagation starts
	 * @param result result of the simulated game
	 */
	private void backPropagation(Node node, BoardStatus result){

		Node tempNode = node;
		BoardStatus winningResult = isSide1() ? BoardStatus.SIDE1 : BoardStatus.SIDE2;
		BoardStatus losingResult = isSide1() ? BoardStatus.SIDE2 : BoardStatus.SIDE1;

		while (tempNode != null){
			if (tempNode.isSide1() != isSide1()) {
				if (result == winningResult)
					tempNode.incrementWinCount();

				tempNode.incrementVisitCount();
			}else{
				if (result == losingResult){
					tempNode.incrementWinCount();
				}
				tempNode.incrementVisitCount();
			}
			tempNode = tempNode.getParent();
		}
	}

	/**
	 * Returns the child node that has been visited the most times.
	 * @param node parent node
	 * @return the most popular child node
	 */
	private Node getMostPopularChild(Node node){
		if(node.getChildren().isEmpty()) return null;

		Node mostPopular = node.getChildren().getFirst();
		for(Node child : node.getChildren()){
			if(child.getVisitCount() > mostPopular.getVisitCount())
				mostPopular = child;
		}

		return mostPopular;
	}

	/**
	 * Sets an amount of time bot can take to calculate next move.
	 * @param moveTime amount of time in milliseconds bot can take to calculate next move
	 */
	public void setMoveTime(long moveTime) {
		this.moveTime = moveTime;
	}

	/**
	 * Gets amount of time it takes to calculate next move.
	 * @return amount of time bot can take to calculate next move in milliseconds.
	 */
	public long getMoveTime() {
		return moveTime;
	}
}
