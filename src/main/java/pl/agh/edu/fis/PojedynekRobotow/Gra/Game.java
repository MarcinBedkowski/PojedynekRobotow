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

/**
 * Main class responsible for initializing the interface, controlling the game flow and interactions.
 */
public class Game extends Application {
//    private static Game instance;
    private Board board;
    private Bot bot;
    private GameView gameView;
    private MenuView menu;
    private boolean turn;
    Stage globalStage;
    boolean botPresent;
    private ExecutorService threadExecutor;
    boolean botThinks;

    /**
     * Executes the specified move and updates the game state.
     * @param move move to be executed
     */
    public void playOut(Move move){
        try {
            if(botPresent){
                board.performMove(move, turn);
                prepareBoard(board);

                threadExecutor.submit(() -> {
                    botThinks=true;
                    Move botMove = bot.getMove(board);
                    botThinks=false;

                    Platform.runLater(() -> {
                        board.performMove(botMove, !turn);
                        prepareBoard(board);
                        if(board.getStatus() != BoardStatus.IN_PROGRESS){
                            gameView.showWinDialog(board.getStatus()==BoardStatus.SIDE1);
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
            gameView.showWinDialog(board.getStatus()==BoardStatus.SIDE1);
            menu = new MenuView(globalStage);
            attachEventsManu();
        }

    }

    /**
     * Starts the JavaFX application and displays the main menu.
     * @param stage primary application window
     */
    @Override
    public void start(Stage stage) {
        globalStage = stage;
        this.menu = new MenuView(stage);
        attachEventsManu();
        stage.show();
    }

    /**
     * Launches the JavaFX application.
     * @param args command-line arguments
     */
    public static void main(String[] args){
        launch(args);
    }

    /**
     * Attaches click handlers to all board fields.
     */
    public void attachEventsGame() {
        threadExecutor = Executors.newSingleThreadExecutor();
        FieldButton button;

        for (Node node : gameView.getBoardView().getChildren()) {
            button = (FieldButton) node;
            button.setOnAction(e-> handleBoardClick(e));
        }

        globalStage.setOnCloseRequest((e)->threadExecutor.shutdown());
    }

    /**
     * Attaches action handlers to menu buttons.
     * Allows the player to select game mode.
     */
    public void attachEventsManu() {
        menu.getPvp().setOnAction(e->initializePvp());
        menu.getPve().setOnAction(e->initializePve());
//        menu.getEve().setOnAction(e->initializeEve());
    }

    /**
     * Handles clicks on board fields.
     * Allows the player to select a piece and perform a move.
     * @param event button click event
     */
    public void handleBoardClick(ActionEvent event) {
        if(botThinks) return;

        FieldButton button = (FieldButton) event.getTarget();
        FieldButton nextButton;
        Field field = button.getField();
        Piece piece = board.pieceOnField(field);
        Piece selectedPiece;

        if (gameView.getSelectedButton() == null) {
            if (piece != null && board.isSide1(piece) == turn) {
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.rgb(244,244,200), 100);
                for (Move move : field.getPossibleMoves()) {
                    if (board.checkMove(move, turn)) {
                        nextButton = gameView.getButton(move.getEnd());
                        GameView.paintButton(board, nextButton, Color.rgb(236,236,236), 100);
                    }
                }
            }
        } else {
            selectedPiece = board.pieceOnField(gameView.getSelectedButton().getField());

            if (selectedPiece.equals(piece)) {
                prepareBoard(board);
            }else if(board.isSide1(selectedPiece)==board.isSide1(piece)){
                prepareBoard(board);
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.rgb(244,244,200), 100);
                for (Move move : field.getPossibleMoves()) {
                    if (board.checkMove(move, turn)) {
                        nextButton = gameView.getButton(move.getEnd());
                        GameView.paintButton(board, nextButton, Color.rgb(236,236,236), 100);
                    }
                }
            } else {
                Move move = new Move(gameView.getSelectedButton().getField(), field);
                playOut(move);
                prepareBoard(board);
            }
        }

    }

    /**
     * Attaches click handlers to captured pieces so a player can select them.
     */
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

    /**
     * Handles clicks on captured pieces.
     * @param event button click event
     */
    public void handlePlace(ActionEvent event) {
        if(botThinks) return;

        FieldButton button = (FieldButton) event.getTarget();
        FieldButton nextButton;
        Field field = button.getField();
        Piece piece = board.pieceOnField(field);
        Piece selectedPiece;

        if (gameView.getSelectedButton() == null) {
            if (board.isSide1(piece) == turn) {
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.rgb(244,244,200), 50);
                for (Node node : gameView.getBoardView().getChildren()) {
                    nextButton = (FieldButton) node;
                    if (board.pieceOnField(nextButton.getField()) == null){
                        GameView.paintButton(board, nextButton, Color.rgb(236,236,236), 100);
                    }
                }
            }
        } else {
            selectedPiece = board.pieceOnField(gameView.getSelectedButton().getField());
            if (selectedPiece.equals(piece)) {
                prepareBoard(board);
            } else if (board.isSide1(selectedPiece)==board.isSide1(piece)) {
                prepareBoard(board);
                gameView.setSelectedButton(button);
                GameView.paintButton(board, button, Color.rgb(244,244,200), 50);
                for (Node node : gameView.getBoardView().getChildren()) {
                    nextButton = (FieldButton) node;
                    if (board.pieceOnField(nextButton.getField()) == null){
                        GameView.paintButton(board, nextButton, Color.rgb(236,236,236), 100);
                    }
                }
            }

        }
    }

    /**
     * Initializes a new player vs player game, prepares the board.
     */
    public void initializePvp() {
        turn = true;
        board = new Board();
        bot = null;
        gameView = new GameView(globalStage, board);
        botPresent = false;
        attachEventsGame();
    }

    /**
     * Initializes a new player vs computer game, prepares the board.
     */
    public void initializePve() {
        turn = true;
        board = new Board();
        bot = new Bot(false);
        gameView = new GameView(globalStage, board);
        botPresent = true;
        botThinks=false;
        attachEventsGame();
    }

    /**
     * Refreshes the graphical representation of the board.
     * Redraws all elements and reattaches event handlers.
     * @param board board to be displayed
     */
    public void prepareBoard(Board board) {
        gameView.drawBoard(board);
        attachEventsPieces();
    }
}
