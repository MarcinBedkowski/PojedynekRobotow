package pl.edu.agh.fis.PojedynekRobotow.Gracze;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.edu.agh.fis.PojedynekRobotow.Gracze.MonteCarlo.Node;
import pl.edu.agh.fis.PojedynekRobotow.Gracze.MonteCarlo.Tree;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Board;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Field;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

class BotTest {
	Tree tree;
	Board startBoard;
//	Node youngestChild;

	@BeforeEach
	void setUp(){
		startBoard = new Board(new char[][]{
				{'r', 'y', 'g'},
				{'_', 'B', '_'},
				{'_', '_', '_'},
				{'G', 'Y', 'R'}
		});
		tree=new Tree(startBoard,false);

		Move[] moves = {
				new Move(Field.of(1,0),Field.of(1,1)),
				new Move(Field.of(1,3),Field.of(1,2)),
				new Move(Field.of(1,1),Field.of(1,2))		//teraz strona false (czyli 2) powinna wygrać
		};

		Node prevNode=tree.getRoot();
		Node tempNode;
		for(Move move : moves){
			tempNode=new Node(prevNode.getBoardImage(),move,prevNode.isSide1());
			tempNode.setParent(prevNode);
			prevNode.getChildren().add(tempNode);
			prevNode=tempNode;
		}
//		youngestChild=prevNode;
	}

	@Test
	void testBackpropagate(){
		Node tempNode = tree.getRoot();

		while(!tempNode.getChildren().isEmpty()){
//			System.out.println(tempNode);
			tempNode=tempNode.getChildren().get(0);
		}

		Method backpropagate;
		try {
			backpropagate=Bot.class.getDeclaredMethod("backPropagation",Node.class, BoardStatus.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		backpropagate.setAccessible(true);
		try {
			backpropagate.invoke(new Bot(false), tempNode, BoardStatus.SIDE2);
		} catch (IllegalAccessException|InvocationTargetException e) {
			throw new RuntimeException(e);
		}

		tempNode=tree.getRoot();
		while(!tempNode.getChildren().isEmpty()){
			if(tempNode.isSide1())
				assertEquals(1,tempNode.getWinCount());
			else
				assertEquals(0,tempNode.getWinCount());
			assertEquals(1,tempNode.getVisitCount());
			tempNode=tempNode.getChildren().get(0);
		}
	}

	@Test
	void testSelectPromisingNode(){
		Node tempNode=tree.getRoot();
		Node promisingNode;
		while(!tempNode.getChildren().isEmpty()){
//			System.out.println(tempNode);
			tempNode=tempNode.getChildren().get(0);
		}

		Method selectPromisingNode;
		try {
			selectPromisingNode=Bot.class.getDeclaredMethod("selectPromisingNode",Node.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		selectPromisingNode.setAccessible(true);
		try {
			promisingNode=(Node)selectPromisingNode.invoke(new Bot(false),tree.getRoot());
		} catch (IllegalAccessException|InvocationTargetException e) {
			throw new RuntimeException(e);
		}
		assertSame(tempNode, promisingNode);
	}

	@Test
	void testExpandNode() {
		Set<Move> expectedMoves=new TreeSet<>(Move.getComparator());
		Set<Move> resultMoves=new TreeSet<>(Move.getComparator());
		expectedMoves.addAll(Arrays.asList(
			new Move(Field.of(1,0), Field.of(0,1)),
			new Move(Field.of(1,0), Field.of(1,1)),
			new Move(Field.of(1,0), Field.of(2,1)),
			new Move(Field.of(0,0), Field.of(0,1)),
			new Move(Field.of(2,0), Field.of(1,1))
		));

		Node testNode=new Node(startBoard,false);
		Method expandNode;
		try {
			expandNode=Bot.class.getDeclaredMethod("expandNode", Node.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		expandNode.setAccessible(true);
		try {
			expandNode.invoke(new Bot(false),testNode);
		} catch (IllegalAccessException|InvocationTargetException e) {
			throw new RuntimeException(e);
		}
		assertEquals(expectedMoves.size(),testNode.getChildren().size());
		for(Node child : testNode.getChildren()){
			resultMoves.add(child.getLastMove());
		}
		assertEquals(expectedMoves,resultMoves);
	}

	@Test
	void testSimulateRandomPlayout(){
		Method simulateRandomPlayout;
		BoardStatus resultStatus=BoardStatus.IN_PROGRESS;
		Node testNode=new Node(startBoard,false);

		int side1WinsCounter=0;

		try {
			simulateRandomPlayout=Bot.class.getDeclaredMethod("simulateRandomPlayout", Node.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		simulateRandomPlayout.setAccessible(true);

		for (int i = 0; i < 10_000; i++) {
			try {
				assertDoesNotThrow(()->simulateRandomPlayout.invoke(new Bot(false),testNode));
				resultStatus=(BoardStatus) simulateRandomPlayout.invoke(new Bot(false),testNode);
			} catch (IllegalAccessException|InvocationTargetException e) {
				throw new RuntimeException(e);
			}
			switch (resultStatus){
				case SIDE1 -> side1WinsCounter++;
				case IN_PROGRESS -> throw new RuntimeException("resultStatus is unassigned (loop index: "+i+").");
			}
		}
//		System.out.println(side1WinsCounter);
		assertTrue(side1WinsCounter>4_000);
		assertTrue(side1WinsCounter<6_000);
	}

	@Test
	void testGetMostPopularChild(){
		Node root=new Node(startBoard,false);
		Node resultNode;
		Method expandNode,getMostPopularChild;
		Random gen=new Random();
		int expectedVisitCount=0;

		try {
			expandNode=Bot.class.getDeclaredMethod("expandNode", Node.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		expandNode.setAccessible(true);
		try {
			expandNode.invoke(new Bot(true),root);
		} catch (IllegalAccessException|InvocationTargetException e) {
			throw new RuntimeException(e);
		}

		for(Node child:root.getChildren()){
			int maxI= gen.nextInt(1_000);
			if (maxI>expectedVisitCount) expectedVisitCount=maxI;
			for (int i = 0; i < maxI; i++) {
				child.incrementVisitCount();
			}
		}

		try {
			getMostPopularChild=Bot.class.getDeclaredMethod("getMostPopularChild", Node.class);
		} catch (NoSuchMethodException e) {
			throw new RuntimeException(e);
		}
		getMostPopularChild.setAccessible(true);
		try {
			resultNode=(Node) getMostPopularChild.invoke(new Bot(false),root);
		} catch (IllegalAccessException|InvocationTargetException e) {
			throw new RuntimeException(e);
		}

		assertEquals(expectedVisitCount,resultNode.getVisitCount());
	}

	@Test
	void testGetSetMove(){
		Bot testBot=new Bot(false,1_000);
		assertEquals(1_000,testBot.getMoveTime());
		testBot.setMoveTime(5_000);
		assertEquals(5_000,testBot.getMoveTime());
		testBot=new Bot(false);
		assertEquals(3_000,testBot.getMoveTime());
	}

	@Test
	void testGetMove(){
		Bot topBot=new Bot(false,500);
		Bot bottomBot=new Bot(true, 500);
		Move move;
		boolean currentSide=false;

		while(BoardStatus.IN_PROGRESS==startBoard.getStatus()){
			System.out.println("---");
			if(currentSide){
				move=bottomBot.getMove(startBoard);
			} else {
				move=topBot.getMove(startBoard);
			}
			assertTrue(startBoard.checkMove(move,currentSide));
			startBoard.performMove(move,currentSide);
			currentSide = !currentSide;
		}
		assertNotSame(BoardStatus.IN_PROGRESS, startBoard.getStatus());
		System.out.println(startBoard.getStatus() == BoardStatus.SIDE1 ? 1 : 2);
	}
}