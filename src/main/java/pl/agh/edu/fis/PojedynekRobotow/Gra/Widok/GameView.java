package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import pl.agh.edu.fis.PojedynekRobotow.Pionki.Piece;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;

public class GameView {
	private GridPane gridPane;
	ToggleGroup group;
	ToggleButton[][] buttons;

	public GameView(Stage stage, Board board) {
		gridPane = new GridPane();
		group = new ToggleGroup();
		buttons = new ToggleButton[Board.MAX_X][Board.MAX_Y];
		ToggleButton button;

		for (int i = 0; i < Board.MAX_X; i++) {
			for (int j = 0; j < Board.MAX_Y; j++) {
				button = new ToggleButton();
				button.setMinSize(100,100);
				buttons[i][j]=button;
				group.getToggles().add(button);
				gridPane.add(button, i, j);
			}
		}

		drawBoard(board);

		gridPane.setMinSize(300, 400);
		Scene scene = new Scene(gridPane);
		stage.setScene(scene);
		stage.setTitle("Początek");
		stage.show();
	}

	public void drawBoard(Board board) {
		String text;
		Piece piece;
		char sign;

		for (int i = 0; i < Board.MAX_X; i++) {
			for (int j = 0; j < Board.MAX_Y; j++) {
				piece = board.pieceOnField(Field.of(i,j));
				if(piece == null)
					text = "";
				else {
					sign = piece.getSign();
					text = board.isSide1(piece) ? Character.toString(sign) : Character.toString(Character.toLowerCase(sign));
				}
				buttons[i][j].setText(text);
			}
		}
	}

}
