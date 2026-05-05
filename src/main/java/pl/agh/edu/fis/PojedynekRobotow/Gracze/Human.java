package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Board;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.KilledField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;
import java.util.Scanner;

public class Human implements Player{
    Scanner input;
    Human(){
        input = new Scanner(System.in);
    }
    @Override
    public Move getMove(Board board) {
        System.out.println(board);
        System.out.println("Wykonaj następny ruch: (x1,y1) -> (x2,y2) lub (znak,id) -> (x2,y2)");
        int startx,starty,endx,endy, id;
        char sign;
        if(input.hasNextInt()){
            startx=input.nextInt();
            starty=input.nextInt();
            endx=input.nextInt();
            endy= input.nextInt();
            return new Move(new BoardField(startx,starty), new BoardField(endx,endy));
        } else{
            sign=input.next().charAt(0);
            id=input.nextInt();
            endx=input.nextInt();
            endy=input.nextInt();
            return new Move(new KilledField(sign,id),new BoardField(endx,endy));
        }
    }
}
