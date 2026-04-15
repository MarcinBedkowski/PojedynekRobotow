package pl.agh.edu.fis.PojedynekRobotow;

public class GreenRobot extends Piece{
    public GreenRobot(boolean player1){
        super(player1);
        this.setSign('G');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return true;
    }
}
