package pl.agh.edu.fis.PojedynekRobotow.Gra;

import pl.agh.edu.fis.PojedynekRobotow.Gracze.Human;
import pl.agh.edu.fis.PojedynekRobotow.Gracze.Player;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

public class Game {
    private static Game instance;
    private Board board;
    private Player player1;
    private Player player2;

    private Game() {
        this.board = new Board();
        this.player1 = new Human();
        this.player2 = new Human();
    }
    public static Game get(){
        if(instance==null)instance=new Game();
        return instance;
    }

    public void playOut(boolean firstTurn){
        boolean turn=firstTurn;
        while(true){
            if(turn){
                Move move=Game.get().player1.getMove(this.board);
                this.board.performMove(move,turn);
            } else{
                Move move=Game.get().player2.getMove(this.board);
                this.board.performMove(move,turn);
            }
            turn=!turn;
        }
    }

    public static void main(String[] args){
        Game game=Game.get();
        game.playOut(true);
    }

}
