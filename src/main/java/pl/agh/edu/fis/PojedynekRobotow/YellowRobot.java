package pl.agh.edu.fis.PojedynekRobotow;

public class YellowRobot extends Piece{
    public YellowRobot(boolean player1){
        super(player1);
        this.setSign('Y');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return true;
    }
}
