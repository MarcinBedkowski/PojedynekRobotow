package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class EvolvedBlueRobot implements Piece {
    private final int id;
    private final char sign;

    public EvolvedBlueRobot(BlueRobot robot){
        this.id=robot.getId();
        this.sign='E';
    }

    public char getSign(){
        return this.sign;
    }

    public int getId(){
        return this.id;
    }

    @Override
    public boolean canMove(Move move, boolean side) {
        if(move.getStart() instanceof BoardField start) {
            if(move.getEnd() instanceof BoardField end){
                return (abs(start.getX()-end.getX())==1||abs(start.getY()-end.getY())==1)||(side&&start.getY()==end.getY()+1&&abs(start.getX()-end.getX())==1)||(!side&&start.getY()==end.getY()-1&&abs(start.getX()-end.getX())==1);
            } else return false;
        } else return true;
    }
}
