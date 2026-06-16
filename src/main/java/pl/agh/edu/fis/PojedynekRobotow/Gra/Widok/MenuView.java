package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/**
 * Represents the main menu view of the application.
 * Allows the player to choose the game mode.
 */
public class MenuView {
	private VBox root;
	private Label message;
	private Button pvp;
	private Button pve;
	private Button eve;

	/**
	 * Creates and displays the main menu.
	 * @param stage application window
	 */
	public MenuView(Stage stage) {
		message = new Label("Wybierz tryb");
		pvp = new Button("Gracz vs. Gracz");
		pve = new Button("Gracz vs. Bot");
		eve = new Button("Bot vs. Bot");
		Font.loadFont(getClass().getResourceAsStream("American Captain.ttf"), 14);


		root = new VBox(10, message, pvp, pve/*, eve*/);

		Scene scene = new Scene(root);
		System.out.println(getClass().getResource("menu.css"));
		scene.getStylesheets().add(getClass().getResource("menu.css").toExternalForm());
		message.getStyleClass().add("title");
		stage.setScene(scene);
		stage.centerOnScreen();
		root.requestFocus();
		stage.setTitle("Menu");
	}

	/**
	 * Returns the player vs player button.
	 * @return PvP button
	 */
	public Button getPvp() {
		return pvp;
	}

	/**
	 * Returns the player vs computer button.
	 * @return PvE button
	 */
	public Button getPve() {
		return pve;
	}

	/**
	 * Returns the computer vs computer button.
	 * @return EvE button
	 */
	public Button getEve() {
		return eve;
	}
}
