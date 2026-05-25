package pl.agh.edu.fis.PojedynekRobotow.Gra;

import javafx.application.Application;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.GameView;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Human;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Player;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public class Game extends Application {
//    private static Game instance;
    private Board board;
    private Player player1;
    private Player player2;
    private GameView gameView;

//    private Game() {
//        this.board = new Board();
//        this.player1 = new Human(true);
//        this.player2 = new Bot(false);
//    }
//    public static Game get(){
//        return instance;
//    }

    public void playOut(boolean firstTurn){
        boolean turn=firstTurn;
		Move move;
        while(board.getStatus() == BoardStatus.IN_PROGRESS){
			System.out.println("Strona " + (turn ? "pierwsza." : "druga."));
            try {
                if (turn) {
					move = player1.getMove(this.board);
                } else {
                    move = player2.getMove(this.board);
                }
				this.board.performMove(move, turn);
                turn = !turn;
            } catch(RuntimeException e) {
                System.out.println(e.getMessage());
            }

        }

        System.out.println(board);
		System.out.println("Wygrywa strona " + (board.getStatus() == BoardStatus.SIDE1 ? "pierwsza." : "druga."));
    }

    @Override
    public void start(Stage stage) {
        this.board = new Board();
        this.player1 = new Human(true);
        this.player2 = new Bot(false);
        this.gameView = new GameView(stage, board);
    }

    public static void main(String[] args){
        launch(args);
    }

}
