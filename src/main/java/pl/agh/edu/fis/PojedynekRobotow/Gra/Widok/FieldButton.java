package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Node;
import javafx.scene.control.Button;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;

public class FieldButton extends Button {
	int x;
	int y;

	public FieldButton(int x, int y) {
		super();
		this.x=x;
		this.y=y;
		getStyleClass().add("field");
	}

	public FieldButton(String text, int x, int y) {
		super(text);
		this.x=x;
		this.y=y;
	}

	public FieldButton(String text, Node graphic, int x, int y) {
		super(text, graphic);
		this.x=x;
		this.y=y;
	}

	public Field getField() {
		return Field.of(x, y);
	}
}
