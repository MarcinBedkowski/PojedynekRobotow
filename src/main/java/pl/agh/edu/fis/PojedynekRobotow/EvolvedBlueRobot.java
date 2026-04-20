package pl.agh.edu.fis.PojedynekRobotow;

import static java.lang.Math.abs;

public class EvolvedBlueRobot extends Piece {
    public EvolvedBlueRobot(BlueRobot robot){
        super(robot.isPlayer1());
        this.setSign('E');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return (abs(start.getX()-end.getX())==1||abs(start.getY()-end.getY())==1)||(this.isPlayer1()&&start.getY()==end.getY()+1&&abs(start.getX()-end.getX())==1)||(!this.isPlayer1()&&start.getY()==end.getY()-1&&abs(start.getX()-end.getX())==1);
    }
}
