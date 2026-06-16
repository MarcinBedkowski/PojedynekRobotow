package pl.edu.agh.fis.PojedynekRobotow.Gracze;

import pl.edu.agh.fis.PojedynekRobotow.Plansza.Board;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Field;
import pl.edu.agh.fis.PojedynekRobotow.Plansza.Move;

import java.util.Scanner;

/**
 * Represents a human player.
 */
public class Human extends Player{
    /**
     * Selects the side of the board on which the player plays.
     * @param side1 the side of a player
     */
    public Human(boolean side1){
        super(side1);
    }

    /**
     * Takes a player's move from console input.
     * @param board the current board
     * @return a move which a player wants to make
     */
    @Override
    public Move getMove(Board board) {
        Scanner input = new Scanner(System.in);
        System.out.println(board);
        System.out.println("Wykonaj następny ruch: (x1,y1) -> (x2,y2) lub (znak,id) -> (x2,y2)");
        int startx,starty,endx,endy,id;
        char sign;
        if(input.hasNextInt()){
            startx=input.nextInt();
            starty=input.nextInt();
            endx=input.nextInt();
            endy= input.nextInt();
            return new Move(Field.of(startx,starty), Field.of(endx,endy));
        } else{
            sign=input.next().charAt(0);
            id=input.nextInt();
            endx=input.nextInt();
            endy=input.nextInt();
            return new Move(Field.of(sign,id),Field.of(endx,endy));
        }
    }
}
