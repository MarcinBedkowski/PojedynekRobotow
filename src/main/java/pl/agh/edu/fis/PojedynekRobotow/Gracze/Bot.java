package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Node;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Tree;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.List;
import java.util.Random;

public class Bot extends Player {
	private long moveTime;
	public Bot(boolean side1) {
		super(side1);
		moveTime=3_000;
	}

	public Bot(boolean side1,long time) {
		super(side1);
		moveTime=time;
	}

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
//		System.out.println(monteTree.getRoot());
//		System.out.println("\n---\n");
//		System.out.println(winnerNode);
		return winnerNode.getLastMove();
	}

	private Node selectPromisingNode(Node parentNode){
		Node node = parentNode;
		while(!node.getChildren().isEmpty()){
			node = node.findBestNodeWithUCT();
		}
		return node;
	}

	private void expandNode(Node node){
		List<Move> possibleMoves = node.getBoardImage().getAllPossibleMoves(node.isSide1());
		for(Move move : possibleMoves){
			Node childNode = new Node(node.getBoardImage(), move, node.isSide1());
			childNode.setParent(node);
			node.getChildren().add(childNode);
		}
	}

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

	private Node getMostPopularChild(Node node){
		if(node.getChildren().isEmpty()) return null;

		Node mostPopular = node.getChildren().getFirst();
		for(Node child : node.getChildren()){
			if(child.getVisitCount() > mostPopular.getVisitCount())
				mostPopular = child;
		}

		return mostPopular;
	}

	public void setMoveTime(long moveTime) {
		this.moveTime = moveTime;
	}

	public long getMoveTime() {
		return moveTime;
	}
}
