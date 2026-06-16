package pl.agh.edu.fis.PojedynekRobotow.Pionki;

import pl.agh.edu.fis.PojedynekRobotow.Plansza.Field;
import pl.agh.edu.fis.PojedynekRobotow.Plansza.Move;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Represents the blue robot.
 */
public class BlueRobot implements Piece {
    private static final BlueRobot[] instances=new BlueRobot[2];
    private static int count=0;
    private final int id;
    private final char sign;
    private final String imageStyle;
    private final String imageStyleRev;

    /**
     * Creates an instance of a blue robot with given ID.
     * @param id the ID of the blue robot to be created
     */
    private BlueRobot(int id){
        this.id=id;
        this.sign='B';
        this.imageStyle = "./src/main/resources/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/blue.png";
        this.imageStyleRev = "./src/main/resources/pl/agh/edu/fis/PojedynekRobotow/Gra/Widok/bluerev.png";
    }

    /**
     * Returns an instance of a robot with a given ID. If it doesn't already exist, it creates a new one.
     * There can only be a maximum of two instances at once.
     * @param id ID of a robot which will be returned
     * @return a robot with given ID
     */
    public static BlueRobot get(int id){
        for(int i=0;i<count;i++){
            if(instances[i].id==id)return instances[i];
        }
        if(count>=2){
            throw new RuntimeException("Można utworzyć maksymalnie 2 instancje");
        }
        BlueRobot newRobot = new BlueRobot(id);
        instances[count]=newRobot;
        count++;
        return newRobot;

    }

    /**
     * Returns first instance of a robot. If it doesn't already exist, it creates a new one with correct id.
     * @return first instance of robot
     */
    public static BlueRobot getFirst(){
        if(instances[0]==null){
            if(instances[1]!=null)
                instances[0]=new BlueRobot(instances[1].id-1);
            else
                instances[0]=new BlueRobot(0);
        }
        return instances[0];
    }

    /**
     * Returns second instance of a robot. If it doesn't already exist, it creates a new one with correct id.
     * @return second instance of robot
     */
    public static BlueRobot getSecond(){
        if(instances[1]==null){
            if(instances[0]!=null)
                instances[1]=new BlueRobot(instances[0].id+1);
            else
                instances[1]=new BlueRobot(1);
        }
        return instances[1];
    }

    /**
     * Returns the sign of a robot.
     * @return 'B'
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
     * This robot can only move one field in the direction of the opponent's side.
     * @param move a move you want to perform
     * @param side a side of the player who performs the move
     * @return true if a move is viable, false otherwise
     */
    @Override
    public boolean canMove(Move move,boolean side) {
        Field start = move.getStart();
        Field end = move.getEnd();


        if(start.isFormBoard()) {
            if(end.isFormBoard()){
                return ((side && start.getY() == end.getY() + 1) || (!side && start.getY() == end.getY() - 1)) && start.getX() == end.getX();
            } else return false;
        } else return true;
    }

    /**
     * Returns the path to the file which represents the piece graphically.
     * @return path to the image file
     */
    public String getImageStyle() {
        return imageStyle;
    }

    /**
     * Returns the path to the file which represents the reversed piece graphically.
     * @return path to the reversed image file
     */
    public String getImageStyleRev() {
        return imageStyleRev;
    }
}
