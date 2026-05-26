package pl.agh.edu.fis.PojedynekRobotow.Gra;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.FieldButton;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.GameView;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Human;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Player;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public class Game extends Application {
//    private static Game instance;
    private Board board;
    private Player player1;
    private Player player2;
    private GameView gameView;
    private boolean turn;

//    private Game() {
//        this.board = new Board();
//        this.player1 = new Human(true);
//        this.player2 = new Bot(false);
//    }
//    public static Game get(){
//        return instance;
//    }

    public void playOut(boolean firstTurn){
        turn = firstTurn;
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
        this.turn=true;
        this.board = new Board();
        this.player1 = new Human(true);
        this.player2 = new Bot(false);
        this.gameView = new GameView(stage, board);
        attachEvents();
    }

    public static void main(String[] args){
        launch(args);
    }

    public void attachEvents() {
        FieldButton button;

        for (Node node : gameView.getBoardView().getChildren()) {
            button = (FieldButton) node;
            button.setOnAction(e-> handleBoardClick(e));
        }
    }

    public void handleBoardClick(ActionEvent event) {
        FieldButton button = (FieldButton) event.getTarget();
        FieldButton nextButton;
        Field field = button.getField();
        Piece piece = board.pieceOnField(field);
        Piece selectedPiece;

        try {

            if (gameView.getSelectedButton() == null) {
                if (piece != null && board.isSide1(piece) == turn) {
                    gameView.setSelectedButton(button);
                    button.setStyle("-fx-background-color: lightblue");
                    for (Move move : field.getPossibleMoves()) {
                        if (board.checkMove(move, turn)) {
                            nextButton = gameView.getButton(move.getEnd());
                            nextButton.setStyle("-fx-background-color: lightyellow");
                        }
                    }
                }
            } else {
                selectedPiece = board.pieceOnField(gameView.getSelectedButton().getField());

                if (selectedPiece.equals(piece)) {
                    gameView.drawBoard(board);
                } else {
                    Move move = new Move(gameView.getSelectedButton().getField(), field);
                    board.performMove(move, turn);
                    turn = !turn;
                    gameView.drawBoard(board);
                }
            }

        }catch(RuntimeException e) {
            System.out.println(e.getMessage());
        }

    }
}
