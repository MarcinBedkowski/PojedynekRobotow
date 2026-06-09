package pl.agh.edu.fis.PojedynekRobotow.Gra.Widok;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class MenuView {
	private VBox root;
	private Label message;
	private Button pvp;
	private Button pve;
	private Button eve;

	public MenuView(Stage stage) {
		message = new Label("Wybierz tryb");
		pvp = new Button("Gracz vs. Gracz");
		pve = new Button("Gracz vs. Bot");
		eve = new Button("Bot vs. Bot");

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

	public Button getPvp() {
		return pvp;
	}

	public Button getPve() {
		return pve;
	}

	public Button getEve() {
		return eve;
	}
}
