package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Node;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Tree;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.UCT;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Random;

public class Bot extends Player {
	public Bot(boolean side1) {
		super(side1);
	}
	@Override
	public Move getMove(Board board){
		long end = System.currentTimeMillis() + 3_000;
		int iter = 0;

		Tree monteTree = new Tree(board, isSide1());
		Node rootNode = monteTree.getRoot();
//		System.out.println("Root node----");
//		System.out.println(rootNode);

		while (System.currentTimeMillis() < end){
//			iter++;
//			System.out.println("Iter=" + iter + "---");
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
//		System.out.println(rootNode);
		return winnerNode.getLastMove();
	}

	private Node selectPromisingNode(Node parentNode){
//		System.out.println("Select---");
		Node node = parentNode;
		while(!node.getChildren().isEmpty()){
			node = UCT.findBestNodeWithUCT(node);
		}
//		System.out.println(node);
		return node;
	}

	private void expandNode(Node node){
//		System.out.println("Expand---Start---");
		List<Move> possibleMoves = node.getBoardImage().getAllPossibleMoves(node.isSide1());
		for(Move move : possibleMoves){
			Node childNode = new Node(node.getBoardImage(), move, node.isSide1());
//			System.out.println(childNode);
			childNode.setParent(node);
			node.getChildren().add(childNode);
		}
//		System.out.println("Expand---End---");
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
//		System.out.println("Playout=" + tempBoard.getStatus());
		return tempBoard.getStatus();
	}

	private void backPropagation(Node node, BoardStatus result){
//		System.out.println("Backpropagation---Start---");

		Node tempNode = node;
		BoardStatus winningResult = isSide1() ? BoardStatus.SIDE1 : BoardStatus.SIDE2;
		Random gen = new Random();

//		System.out.println("Winning="+winningResult);

		while (tempNode != null){
			if (tempNode.isSide1() != isSide1()) {
				if (result == winningResult)
					tempNode.incrementWinCount();

				tempNode.incrementVisitCount();
			}else{
				tempNode.incrementVisitCount();
				tempNode.incrementWinCount();
			}
//			System.out.println(tempNode);
			tempNode = tempNode.getParent();
		}
//		System.out.println("Backpropagation---end---");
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
}
