package pl.agh.edu.fis.PojedynekRobotow.Gra;

import pl.agh.edu.fis.PojedynekRobotow.Gracze.Bot;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Human;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Player;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardStatus;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public class Game {
    private static Game instance;
    private Board board;
    private Player player1;
    private Player player2;

    private Game() {
        this.board = new Board();
        this.player1 = new Bot(true);
        this.player2 = new Human(false);
    }
    public static Game get(){
        if(instance==null)instance=new Game();
        return instance;
    }

    public void playOut(boolean firstTurn){
        boolean turn=firstTurn;
		Move move;
        while(board.getStatus() == BoardStatus.IN_PROGRESS){
			System.out.println("Strona " + (turn ? "pierwsza." : "druga."));

//            System.out.println(board);

            try {
                if (turn) {
					move = Game.get().player1.getMove(this.board);
                } else {
                    move = Game.get().player2.getMove(this.board);
                }
				this.board.performMove(move, turn);
                turn = !turn;
            } catch(RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }

		System.out.println("Wygrywa strona " + (board.getStatus() == BoardStatus.SIDE1 ? "pierwsza." : "druga."));
    }

    public static void main(String[] args){
        Game game=Game.get();
        game.playOut(true);
    }

}
