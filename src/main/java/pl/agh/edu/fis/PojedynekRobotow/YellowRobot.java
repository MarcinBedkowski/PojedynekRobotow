package pl.agh.edu.fis.PojedynekRobotow;

import static java.lang.Math.abs;

public class YellowRobot extends Piece{
    public YellowRobot(boolean player1){
        super(player1);
        this.setSign('Y');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return abs(start.getX() - end.getX()) < 2 && abs(start.getY() - end.getY()) < 2 && (start != end);
    }
}
