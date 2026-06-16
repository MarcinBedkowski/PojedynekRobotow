package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;

/**
 * Represents the graphical display of the board and interaction with the game.
 */
public class GameView {
	private BorderPane root;
	private GridPane boardView;
	private FieldButton selectedButton;
	private HBox topPieces;
	private HBox bottomPieces;

	/**
	 * Creates the graphical game view for the given board.
	 * @param stage application window
	 * @param board board to be displayed
	 */
	public GameView(Stage stage, Board board) {
		root = new BorderPane();
		boardView = new GridPane();
		FieldButton button;
		Font font=Font.loadFont(getClass().getResourceAsStream("American Captain.ttf"), 14);

		for (int i = 0; i < Board.MAX_X; i++) {
			for (int j = 0; j < Board.MAX_Y; j++) {
				button = new FieldButton(i,j);
				button.getStyleClass().add("board-field");
				button.setMinSize(100,100);
				boardView.add(button, i, j);
			}
		}

		drawBoard(board);

		boardView.setMinSize(300, 400);
		boardView.setMaxSize(300, 400);

		StackPane boardContainer = new StackPane(boardView);
		boardContainer.getStyleClass().add("board-container");

		boardContainer.setPrefSize(100, 100);
		boardContainer.setMaxSize(100, 100);

		root.setCenter(boardContainer);
		root.setMinHeight(500);

		topPieces.setPrefHeight(80);
		topPieces.setMinHeight(80);
		topPieces.setMaxHeight(80);


		bottomPieces.setPrefHeight(80);
		bottomPieces.setMinHeight(80);
		bottomPieces.setMaxHeight(80);


		Scene scene = new Scene(root);
		scene.getStylesheets().add(getClass().getResource("game.css").toExternalForm());
		root.getStyleClass().add("game-root");
		boardView.getStyleClass().add("board");
		stage.setScene(scene);
		stage.setTitle("Gra");
		stage.centerOnScreen();
		stage.show();
		root.requestFocus();
	}

	/**
	 * Displays a dialog informing the players about the winner.
	 * @param turn indicates which player won the game
	 */
	public void showWinDialog(boolean turn){
		Alert winAlert = new Alert(Alert.AlertType.INFORMATION);
		winAlert.setTitle("Koniec gry");
		winAlert.setHeaderText(null);
		winAlert.setContentText("K o n i e c    g r y\n"+ (turn ? "W y g r y w a    g r a c z    d o l n y ." : "W y g r y w a    g r a c z    g o r n y ."));

		winAlert.getDialogPane().getStylesheets().add(getClass().getResource("game.css").toExternalForm());
		winAlert.getDialogPane().getStyleClass().add("win-dialog");
		Button okButton = (Button) winAlert.getDialogPane().lookupButton(ButtonType.OK);
		okButton.setText("Powrót do menu");

		winAlert.showAndWait();
	}

	/**
	 * Updates the graphical representation of the board.
	 * Refreshes all board fields and captured pieces.
	 * @param board board to be displayed
	 */
	public void drawBoard(Board board) {
		selectedButton = null;
		FieldButton button;

		topPieces = new HBox();
		topPieces.setMinHeight(50);
		bottomPieces = new HBox();
		bottomPieces.setMinHeight(50);

		root.setTop(topPieces);
		root.setBottom(bottomPieces);

		for(Field field : board.getFields()){
			if(!field.isFormBoard()) {
				button = new FieldButton(field.getX(), field.getY());
				button.getStyleClass().add("captured-field");
				button.setMinSize(50,50);
				paintButton(board, button, Color.rgb(179,179,179), 50);
				if(board.isSide1(board.pieceOnField(field))) {
					bottomPieces.getChildren().add(button);
				} else {
					topPieces.getChildren().add(button);
				}
			}
		}

		for(Node node : boardView.getChildren()){
			button = (FieldButton) node;
			paintButton(board, button, Color.rgb(179,179,179), 100);
		}
	}

	/**
	 * Returns the root of the game view.
	 * @return root BorderPane
	 */
	public BorderPane getRoot() {
		return root;
	}

	/**
	 * Returns the grid containing board fields.
	 * @return board grid
	 */
	public GridPane getBoardView() {
		return boardView;
	}

	/**
	 * Returns the currently selected field button.
	 * @return selected button or null if none is selected
	 */
	public FieldButton getSelectedButton() {
		return selectedButton;
	}

	/**
	 * Sets the currently selected field button.
	 * @param selectedButton selected button
	 */
	public void setSelectedButton(FieldButton selectedButton) {
		this.selectedButton = selectedButton;
	}

	/**
	 * Returns the button corresponding to the specified field.
	 * @param field searched field
	 * @return matching button or null if not found
	 */
	public FieldButton getButton(Field field) {
		FieldButton button;

		for(Node node : boardView.getChildren()) {
			button = (FieldButton) node;
			if(field.equals(button.getField()))
				return button;
		}

		return null;
	}

	/**
	 * Updates the appearance of a field button.
	 * @param board current board state
	 * @param button button to be painted
	 * @param fill background color
	 * @param size size of the displayed image
	 */
	public static void paintButton(Board board, FieldButton button, Paint fill, int size) {
		Piece piece = board.pieceOnField(button.getField());
		InputStream inputImage;
		String imageStyle;
		BackgroundFill color = new BackgroundFill(fill, new CornerRadii(0), new Insets(0));

		if (piece != null) {
			imageStyle = board.isSide1(piece) ? piece.getImageStyle() : piece.getImageStyleRev();
			try {
				inputImage = new ByteArrayInputStream(Files.readAllBytes(Path.of(imageStyle)));
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
			BackgroundImage image = new BackgroundImage(new Image(inputImage, size, size, false, true), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, BackgroundSize.DEFAULT);
			button.setBackground(new Background(Collections.singletonList(color), Collections.singletonList(image)));
		} else {
			button.setBackground(new Background(color));
		}
	}

	/**
	 * Returns the container displaying captured pieces belonging to the upper player.
	 * @return upper captured pieces container
	 */
	public HBox getTopPieces() {
		return topPieces;
	}

	/**
	 * Returns the container displaying captured pieces belonging to the lower player.
	 * @return lower captured pieces container
	 */
	public HBox getBottomPieces() {
		return bottomPieces;
	}

	/**
	 * After redrawing board all external handles to captured pieces are not actual. Method takes outdated button and returns the same button but actual.
	 * @param oldButton outdated button
	 * @return actual button
	 */
	public FieldButton refreshButton(FieldButton oldButton){
		FieldButton freshButton;

		for(Node node:topPieces.getChildren()){
			freshButton=(FieldButton) node;
			if(freshButton.getField()==oldButton.getField()){
				return freshButton;
			}
		}

		for(Node node:bottomPieces.getChildren()){
			freshButton=(FieldButton) node;
			if(freshButton.getField()==oldButton.getField()){
				return freshButton;
			}
		}

		return null;
	}
}
