package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.BoardField;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class BlueRobot implements Piece {
    private static final BlueRobot[] instances=new BlueRobot[2];
    private static int count=0;
    private final int id;
    private char sign;
    private boolean evolved;

    private BlueRobot(int id){
        this.id=id;
        this.sign='B';
        this.evolved=false;
    }

    public static BlueRobot get(int id){
        for(int i=0;i<count;i++){
            if(instances[i].id==id)return instances[i];
        }
        if(count>=2){
            throw new RuntimeException("Można utworzyć maksymalnie 2 instancje");
        }
        BlueRobot newRobot = new BlueRobot(count);
        instances[count]=newRobot;
        count++;
        return newRobot;

    }

    public char getSign(){
        return this.sign;
    }

    public int getId(){
        return this.id;
    }

    public void evolve(){
        this.evolved=true;
        this.sign='E';
    }

    @Override
    public boolean canMove(Move move) {
        if(move.getStart() instanceof BoardField start) {
            if(move.getEnd() instanceof BoardField end){
                /*
                if(!evolved) {
                    //return ((this.isPlayer1() && start.getY() == end.getY() + 1) || (!this.isPlayer1() && start.getY() == end.getY() - 1));
                } else{
                    return (abs(start.getX()-end.getX())==1||abs(start.getY()-end.getY())==1)||(this.isPlayer1()&&start.getY()==end.getY()+1&&abs(start.getX()-end.getX())==1)||(!this.isPlayer1()&&start.getY()==end.getY()-1&&abs(start.getX()-end.getX())==1);
                }
                */
                return true;
            } else return false;
        } else return true;
    }
}
