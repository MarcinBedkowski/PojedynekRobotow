package pl.agh.edu.fis.PojedynekRobotow;

public class RedRobot extends Piece{
    public RedRobot(boolean player1){
        super(player1);
        this.setSign('R');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return true;
    }
}
