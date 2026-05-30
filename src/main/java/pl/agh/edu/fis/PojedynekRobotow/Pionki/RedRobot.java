package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import static java.lang.Math.abs;

public class RedRobot implements Piece {
    private static final RedRobot[] instances=new RedRobot[2];
    private static int count=0;
	private final int id;
    private final char sign;

    private RedRobot(int id){
        this.id=id;
        this.sign='R';
    }

	//Tu chodzi o to że można zrobić konstruktor prywatny i ograniczyć ilość instancji do 2, ale o rożnym id.
	public static RedRobot get(int id){
		for(int i=0;i<count;i++){
            if(instances[i].id==id)return instances[i];
        }
        if(count>=2){
            throw new RuntimeException("Można utworzyć maksymalnie 2 instancje");
        }
        RedRobot newRobot = new RedRobot(id);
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
            if(end.isFormBoard()) {
                return (abs(start.getX() - end.getX()) == 1 && abs(start.getY() - end.getY()) != 1) || (abs(start.getX() - end.getX()) != 1 && abs(start.getY() - end.getY()) != 1);
            } else return false;
        } else return true;
    }
}
