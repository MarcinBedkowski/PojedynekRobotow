package pl.agh.edu.fis.PojedynekRobotow.Gracze;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.*;

import java.util.Scanner;

public class Human extends Player{
    public Human(boolean side1){
        super(side1);
    }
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
