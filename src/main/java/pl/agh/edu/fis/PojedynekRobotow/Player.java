package pl.agh.edu.fis.PojedynekRobotow;

import java.util.ArrayList;

public class Player {
    private boolean side1;
    private boolean AI;
    private ArrayList<Piece> killedPieces;
    public Player(boolean side1, boolean AI){
        this.side1=side1;
        this.AI=AI;
        this.killedPieces=new ArrayList<>();
    }
    public boolean isSide1(){
        return side1;
    }
    public boolean isAI(){
        return AI;
    }
    public void killPiece(Piece piece){

        piece.changePlayer();
        this.getKilledPieces().add(piece);
    }
    public ArrayList<Piece> getKilledPieces(){
        return this.killedPieces;
    }
    public void displayKilledPieces(){
        if(!this.getKilledPieces().isEmpty()){
            System.out.println("Zbite piony ("+this.toString()+"): ");
            for(Piece piece:this.getKilledPieces()){
                System.out.print(piece.getSign()+" ");
            }
            System.out.println();
        }
    }
    @Override
    public String toString(){
        if (this.isSide1())return "Player1";
        else return "Player2";
    }

}
