package pl.agh.edu.fis.PojedynekRobotow;

public class Player {
    private boolean side1;
    private boolean AI;
    public Player(boolean side1, boolean AI){
        this.side1=side1;
        this.AI=AI;
    }
    public boolean isSide1(){
        return side1;
    }
    public boolean isAI(){
        return AI;
    }
    @Override
    public String toString(){
        if (this.isSide1())return "Player1";
        else return "Player2";
    }
}
