package pl.agh.edu.fis.PojedynekRobotow;

public class Main {
    public static void main(String[] args) {
        Game game=new Game();
        Player player1=new Player(true,false);
        Player player2=new Player(false,false);
        game.startGame(player1, player2);
        game.getBoard().displayBoard();
        game.playerMove(player1,0,3,0,2);
        System.out.println();
        game.getBoard().displayBoard();
        System.out.println(game.getBoard().getField(0,2).getPiece());
    }
}
