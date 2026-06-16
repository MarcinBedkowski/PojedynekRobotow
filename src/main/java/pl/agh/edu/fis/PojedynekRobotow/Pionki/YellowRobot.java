package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.Math.abs;

/**
 * Represents the yellow robot.
 */
public class YellowRobot implements Piece {
    private static final YellowRobot[] instances=new YellowRobot[2];
    private static int count=0;
    private final int id;
    private final char sign;
    private final String imageStyle;
    private final String imageStyleRev;

    /**
     * Creates an instance of a yellow robot with given ID.
     * @param id the ID of the yellow robot to be created
     */
    private YellowRobot(int id){
        this.id=id;
        this.sign='Y';
        this.imageStyle = "./src/main/resources/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/yellow.png";
        this.imageStyleRev = "./src/main/resources/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/yellowrev.png";
    }

    /**
     * Returns an instance of a robot with a given ID. If it doesn't already exist, it creates a new one.
     * There can only be a maximum of two instances at once.
     * @param id ID of a robot which will be returned
     * @return a robot with given ID
     */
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

    /**
     * Returns first instance of a robot. If it doesn't already exist, it creates a new one with correct id.
     * @return first instance of robot
     */
    public static YellowRobot getFirst(){
        if(instances[0]==null){
            if(instances[1]!=null)
                instances[0]=new YellowRobot(instances[1].id-1);
            else
                instances[0]=new YellowRobot(0);
        }
        return instances[0];
    }

    /**
     * Returns second instance of a robot. If it doesn't already exist, it creates a new one with correct id.
     * @return second instance of robot
     */
    public static YellowRobot getSecond(){
        if(instances[1]==null){
            if(instances[0]!=null)
                instances[1]=new YellowRobot(instances[0].id+1);
            else
                instances[1]=new YellowRobot(1);
        }
        return instances[1];
    }

    /**
     * Returns the sign of a robot.
     * @return 'Y'
     */
    public char getSign(){
        return this.sign;
    }

    /**
     * Returns the ID of a robot.
     * @return robot's ID
     */
    public int getId(){
        return this.id;
    }

    /**
     * Checks if a move is viable.
     * This robot can move in every direction.
     * @param move a move you want to perform
     * @param side a side of the player who performs the move
     * @return true if a move is viable, false otherwise
     */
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

    /**
     * Returns the path to the file which represents the piece graphically.
     * @return path to the image file
     */
    @Override
    public String getImageStyle() {
        return imageStyle;
    }

    /**
     * Returns the path to the file which represents the reversed piece graphically.
     * @return path to the reversed image file
     */
    @Override
    public String getImageStyleRev() {
        return imageStyleRev;
    }
}
