package pl.edu.agh.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Node;
import javafx.scene.control.Button;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Field;

/**
 * Represents a button associated with a board field.
 */
public class FieldButton extends Button {
	int x;
	int y;

	/**
	 * Creates a button representing the specified board field.
	 * @param x x-coordinate of the field
	 * @param y y-coordinate of the field
	 */
	public FieldButton(int x, int y) {
		super();
		this.x=x;
		this.y=y;
		getStyleClass().add("field");
	}

	/**
	 * Creates a button with text representing the specified board field.
	 * @param text button text
	 * @param x x-coordinate of the field
	 * @param y y-coordinate of the field
	 */
	public FieldButton(String text, int x, int y) {
		super(text);
		this.x=x;
		this.y=y;
	}

	/**
	 * Creates a button with text and graphic representing the specified board field.
	 * @param text button text
	 * @param graphic button graphic
	 * @param x x-coordinate of the field
	 * @param y y-coordinate of the field
	 */
	public FieldButton(String text, Node graphic, int x, int y) {
		super(text, graphic);
		this.x=x;
		this.y=y;
	}

	/**
	 * Returns the board field represented by this button.
	 * @return corresponding field
	 */
	public Field getField() {
		return Field.of(x, y);
	}
}
