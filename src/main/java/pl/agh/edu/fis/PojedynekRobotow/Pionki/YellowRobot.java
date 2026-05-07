package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class YellowRobot implements Piece {
    private static final YellowRobot[] instances=new YellowRobot[2];
    private static int count=0;
    private final int id;
    private final char sign;

    private YellowRobot(int id){
        this.id=id;
        this.sign='Y';
    }

    public static YellowRobot get(int id){
        for(int i=0;i<count;i++){
            if(instances[i].id==id)return instances[i];
        }
        if(count>=2){
            throw new RuntimeException("Można utworzyć maksymalnie 2 instancje");
        }
        YellowRobot newRobot = new YellowRobot(id);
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

    @Override
    public boolean canMove(Move move, boolean side) {
        Field start = move.getStart();
        Field end = move.getEnd();


        if(start.isFormBoard()) {
            if(end.isFormBoard()){
                return abs(start.getX() - end.getX()) < 2 && abs(start.getY() - end.getY()) < 2 && (start != end);
            } else return false;
        } else return true;
    }
}
