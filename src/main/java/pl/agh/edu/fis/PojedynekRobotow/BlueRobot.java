package pl.agh.edu.fis.PojedynekRobotow;

public class BlueRobot extends Piece{
    public BlueRobot(boolean player1){
        super(player1);
        this.setSign('B');
    }
    public BlueRobot(EvolvedBlueRobot robot){
        super(robot.isPlayer1());
        this.setSign('B');
    }

    @Override
    public boolean canMove(Board board, Field start, Field end) {
        return ((this.isPlayer1()&&start.getY()==end.getY()+1)||(!this.isPlayer1()&&start.getY()==end.getY()-1));
    }
}
