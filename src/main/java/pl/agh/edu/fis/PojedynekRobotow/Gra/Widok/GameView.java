package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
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

public class GameView {
	private BorderPane root;
	private GridPane boardView;
	private FieldButton selectedButton;
	private HBox topPieces;
	private HBox bottomPieces;

	public GameView(Stage stage, Board board) {
		root = new BorderPane();
		boardView = new GridPane();
		FieldButton button;


		for (int i = 0; i < Board.MAX_X; i++) {
			for (int j = 0; j < Board.MAX_Y; j++) {
				button = new FieldButton(i,j);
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

	public void showWinDialog(boolean turn){
		Alert winAlert = new Alert(Alert.AlertType.INFORMATION);
		winAlert.setTitle("Koniec gry");
		winAlert.setHeaderText(null);
		winAlert.setContentText(turn ? "Wygrywa gracz dolny." : "Wygrywa gracz górny.");

		winAlert.getDialogPane().getStylesheets().add(getClass().getResource("game.css").toExternalForm());
		winAlert.getDialogPane().getStyleClass().add("win-dialog");

		winAlert.showAndWait();
	}

	public void drawBoard(Board board) {
		selectedButton = null;
		String text;
		Piece piece;
		char sign;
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
				button.setMinSize(50,50);
				paintButton(board, button, Color.LIGHTGRAY, 50);
				if(board.isSide1(board.pieceOnField(field))) {
					bottomPieces.getChildren().add(button);
				} else {
					topPieces.getChildren().add(button);
				}
			}
		}

		for(Node node : boardView.getChildren()){
			button = (FieldButton) node;
			paintButton(board, button, Color.LIGHTGRAY, 100);
		}
	}

	public BorderPane getRoot() {
		return root;
	}

	public GridPane getBoardView() {
		return boardView;
	}

	public FieldButton getSelectedButton() {
		return selectedButton;
	}

	public void setSelectedButton(FieldButton selectedButton) {
		this.selectedButton = selectedButton;
	}

	public FieldButton getButton(Field field) {
		FieldButton button;

		for(Node node : boardView.getChildren()) {
			button = (FieldButton) node;
			if(field.equals(button.getField()))
				return button;
		}

		return null;
	}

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
			BackgroundImage image = new BackgroundImage(new Image(inputImage, size, size, false, true), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
			button.setBackground(new Background(Collections.singletonList(color), Collections.singletonList(image)));
		} else {
			button.setBackground(new Background(color));
		}
	}

	public HBox getTopPieces() {
		return topPieces;
	}

	public HBox getBottomPieces() {
		return bottomPieces;
	}
}
