package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class BlueRobot extends BlueInstances {
    private final int id;
    private final char sign;

    private BlueRobot(int id){
        this.id=id;
        this.sign='B';
    }

    public BlueRobot(EvolvedBlueRobot robot){
        this.id=robot.getId();
        this.sign='B';
    }

    public static BlueRobot get(int id){
        for(int i=0;i<BlueInstances.count;i++){
            if(BlueInstances.instances[i].getId()==id&&BlueInstances.instances[i] instanceof BlueRobot) return (BlueRobot)BlueInstances.instances[i];
        }
        if(BlueInstances.count>=2){
            throw new RuntimeException("Można utworzyć maksymalnie 2 instancje");
        }
        BlueRobot newRobot = new BlueRobot(BlueInstances.count);
        BlueInstances.instances[BlueInstances.count]=newRobot;
        BlueInstances.count++;
        return newRobot;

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
                return ((side && start.getY() == end.getY() + 1) || (!side && start.getY() == end.getY() - 1));
            } else return false;
        } else return true;
    }
}
