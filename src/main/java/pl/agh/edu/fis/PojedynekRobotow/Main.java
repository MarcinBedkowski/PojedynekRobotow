package pl.agh.edu.fis.PojedynekRobotow;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);
        Game game=new Game();
        Player player1=new Player(true,false);
        Player player2=new Player(false,false);
        game.startGame(player1, player2);
        int startx,starty,endx,endy;
        while(!game.getShouldEnd()) {
            System.out.println("tura: "+game.getTurn());
            player2.displayKilledPieces();
            game.getBoard().displayBoard();
            player1.displayKilledPieces();
            System.out.println("nastepny ruch: (startx, starty, endx, endy)");
            startx = inputReader.nextInt();
            starty = inputReader.nextInt();
            endx = inputReader.nextInt();
            endy = inputReader.nextInt();
            if(!game.playerMove(game.getTurn(), startx, starty, endx, endy)){
                System.out.println("Niepoprawny ruch");
            }
            System.out.print("\n\n\n");
        }
        System.out.println("KONIEC GRY");
    }
}
