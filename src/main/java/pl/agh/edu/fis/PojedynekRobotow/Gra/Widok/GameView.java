package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;

import java.util.ArrayList;
import java.util.List;

public class GameView {
	private BorderPane root;
	private GridPane boardView;
	private FieldButton selectedButton;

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

		root.setCenter(boardView);
		root.setBottom(new Rectangle(200, 100, Color.RED));
		root.setLeft(new Rectangle(100, 200, Color.RED));
		root.setTop(new Rectangle(200, 100, Color.RED));
		root.setRight(new Rectangle(100, 200, Color.RED));

		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Początek");
//		stage.show();
	}

	public void showWinDialog(boolean turn){
		Alert winAlert = new Alert(Alert.AlertType.INFORMATION);
		winAlert.setTitle("Koniec gry");
		winAlert.setHeaderText(null);
		winAlert.setContentText(turn ? "Wygrywa gracz dolny." : "Wygeywa gracz górny.");
		winAlert.showAndWait();
	}

	public void drawBoard(Board board) {
		selectedButton = null;
		String text;
		Piece piece;
		char sign;
		FieldButton button;

		for(Node node : boardView.getChildren()){
			button = (FieldButton) node;
			piece = board.pieceOnField(button.getField());
			if(piece == null) {
				text = "";
			} else {
				sign = piece.getSign();
				text = board.isSide1(piece) ? Character.toString(sign) : Character.toString(Character.toLowerCase(sign));
			}
			button.setText(text);
			button.setStyle("");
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
}
