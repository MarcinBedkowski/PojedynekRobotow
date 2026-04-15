package pl.agh.edu.fis.PojedynekRobotow;

import static java.lang.Math.abs;

public class GreenRobot extends Piece{
    public GreenRobot(boolean player1){
        super(player1);
        this.setSign('G');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return ((abs(start.getX()-end.getX())==1)&&(abs(start.getY()-end.getY())==1));
    }
}
