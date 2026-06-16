package pl.agh.edu.fis.PojedynekRobotow.Gra;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.FieldButton;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.GameView;
import pl.agh.edu.fis.PojedynekRobotow.Gra.Widok.MenuView;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Game extends Application {
//    private static Game instance;
    private Board board;
    private Bot bot;
    private GameView gameView;
    private MenuView menu;
    private boolean turn;
    Stage globalStage; //serce mnie boli, kiedy na to patrzę.
    boolean botPresent;
    private ExecutorService threadExecutor;

    public void playOut(Move move){
        try {
            if(botPresent){
                board.performMove(move, turn);
                prepareBoard(board);

                threadExecutor.submit(() -> {
                    Move botMove = bot.getMove(board);

                    Platform.runLater(() -> {
                        board.performMove(botMove, !turn);
                        prepareBoard(board);
                        if(board.getStatus() != BoardStatus.IN_PROGRESS){
                            gameView.showWinDialog(!turn);
                            menu = new MenuView(globalStage);
                            attachEventsManu();
                        }
                    });
                });

            } else {
                board.performMove(move, turn);
                turn = !turn;
            }
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }


        if(board.getStatus() != BoardStatus.IN_PROGRESS){
            gameView.showWinDialog(!turn);
            menu = new MenuView(globalStage);
            attachEventsManu();
        }

    }

    @Override
    public void start(Stage stage) {
        globalStage = stage;
        this.menu = new MenuView(stage);
        attachEventsManu();
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }

    public void attachEventsGame() {
        threadExecutor = Executors.newSingleThreadExecutor();
        FieldButton button;

        for (Node node : gameView.getBoardView().getChildren()) {
            button = (FieldButton) node;
            button.setOnAction(e-> handleBoardClick(e));
        }

        globalStage.setOnCloseRequest((e)->threadExecutor.shutdown());
    }

    public void attachEventsManu() {
        menu.getPvp().setOnAction(e->initializePvp());
        menu.getPve().setOnAction(e->initializePve());
//        menu.getEve().setOnAction(e->initializeEve());
    }

    public void handleBoardClick(ActionEvent event) {
        FieldButton button = (FieldButton) event.getTarget();
        FieldButton nextButton;
        Field field = button.getField();
        Piece piece = board.pieceOnField(field);
        Piece selectedPiece;

        if (gameView.getSelectedButton() == null) {
            if (piece != null && board.isSide1(piece) == turn) {
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.LIGHTBLUE, 100);
                for (Move move : field.getPossibleMoves()) {
                    if (board.checkMove(move, turn)) {
                        nextButton = gameView.getButton(move.getEnd());
                        GameView.paintButton(board, nextButton, Color.LIGHTYELLOW, 100);
                    }
                }
            }
        } else {
            selectedPiece = board.pieceOnField(gameView.getSelectedButton().getField());

            if (selectedPiece.equals(piece)) {
                prepareBoard(board);
            } else {
                Move move = new Move(gameView.getSelectedButton().getField(), field);
                playOut(move);
                prepareBoard(board);
            }
        }

    }

    public void attachEventsPieces() {
        FieldButton button;

        for(Node node : gameView.getTopPieces().getChildren()) {
            button = (FieldButton) node;
            button.setOnAction(e->handlePlace(e));
        }

        for(Node node : gameView.getBottomPieces().getChildren()) {
            button = (FieldButton) node;
            button.setOnAction(e->handlePlace(e));
        }
    }

    public void handlePlace(ActionEvent event) {
        FieldButton button = (FieldButton) event.getTarget();
        FieldButton nextButton;
        Field field = button.getField();
        Piece piece = board.pieceOnField(field);
        Piece selectedPiece;

        if (gameView.getSelectedButton() == null) {
            if (board.isSide1(piece) == turn) {
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.LIGHTBLUE, 50);
                for (Node node : gameView.getBoardView().getChildren()) {
                    nextButton = (FieldButton) node;
                    if (board.pieceOnField(nextButton.getField()) == null){
                        GameView.paintButton(board, nextButton, Color.LIGHTYELLOW, 100);
                    }
                }
            }
        } else {
            selectedPiece = board.pieceOnField(gameView.getSelectedButton().getField());
            if (selectedPiece.equals(piece)) {
                prepareBoard(board);
            }

        }
    }

    public void initializePvp() {
        turn = true;
        board = new Board();
        bot = null;
        gameView = new GameView(globalStage, board);
        botPresent = false;
        attachEventsGame();
    }

    public void initializePve() {
        turn = true;
        board = new Board();
        bot = new Bot(false);
        gameView = new GameView(globalStage, board);
        botPresent = true;
        attachEventsGame();
    }

    public void prepareBoard(Board board) {
        gameView.drawBoard(board);
        attachEventsPieces();
    }
}
