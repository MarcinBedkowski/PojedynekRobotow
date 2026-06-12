package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Node;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.MonteCarlo.Tree;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class BotTest {
	Tree tree;

	@BeforeEach
	void setUp(){
		Board board = new Board(new char[][]{
				{'r', 'y', 'g'},
				{'_', 'B', '_'},
				{'_', '_', '_'},
				{'G', 'Y', 'R'}
		});
		tree=new Tree(board,false);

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
}