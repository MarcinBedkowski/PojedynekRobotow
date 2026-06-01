package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.Math.abs;

public class RedRobot implements Piece {
    private static final RedRobot[] instances=new RedRobot[2];
    private static int count=0;
	private final int id;
    private final char sign;
    private final String imageStyle;
    private final String imageStyleRev;

    private RedRobot(int id){
        this.id=id;
        this.sign='R';
        this.imageStyle = "./src/main/java/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/RedRobot.png";
        this.imageStyleRev = "./src/main/java/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/RedRobotRev.png";
    }

	//Tu chodzi o to, że można zrobić konstruktor prywatny i ograniczyć ilość instancji do 2, ale o rożnym id.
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
                return (abs(start.getX() - end.getX()) == 1 && start.getY() == end.getY()) || (abs(start.getY() - end.getY()) == 1 && start.getX() == end.getX());
            } else return false;
        } else return true;
    }

    @Override
    public String getImageStyle() {
        return imageStyle;
    }

    @Override
    public String getImageStyleRev() {
        return imageStyleRev;
    }
}
