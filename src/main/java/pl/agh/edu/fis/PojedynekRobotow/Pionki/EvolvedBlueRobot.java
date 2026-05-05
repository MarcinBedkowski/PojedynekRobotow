package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class EvolvedBlueRobot extends BlueInstances {
    private final int id;
    private final char sign;

    private EvolvedBlueRobot(int id){
        this.id=id;
        this.sign='E';
    }

    public EvolvedBlueRobot(BlueRobot robot){
        this.id=robot.getId();
        this.sign='E';
    }

    public static EvolvedBlueRobot get(int id){
        for(int i=0;i<BlueInstances.count;i++){
            if(BlueInstances.instances[i].getId()==id&&BlueInstances.instances[i] instanceof EvolvedBlueRobot) return (EvolvedBlueRobot)BlueInstances.instances[i];
        }
        throw new RuntimeException("Nie istnieje aktualnie żaden EvolvedBlueRobot");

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